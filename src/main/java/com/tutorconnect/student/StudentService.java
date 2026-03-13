package com.tutorconnect.student;

import com.tutorconnect.user.Role;
import com.tutorconnect.user.User;
import com.tutorconnect.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Business logic for student operations.
 * Author: Januka
 */
@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository    userRepository;

    public StudentService(StudentRepository studentRepository, UserRepository userRepository) {
        this.studentRepository = studentRepository;
        this.userRepository    = userRepository;
    }

    /** Register a new student account. */
    public Student register(String username, String password, String email,
                            String fullName, String program, int yearOfStudy) {

        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already taken: " + username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered: " + email);
        }

        User user = new User(username, password, email, fullName, Role.STUDENT);
        userRepository.save(user);

        String studentNumber = generateStudentNumber();
        Student student = new Student(user, studentNumber, program, yearOfStudy);
        return studentRepository.save(student);
    }

    /** Find all students. */
    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    /** Find student by ID. */
    @Transactional(readOnly = true)
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    /** Update student details. */
    public Student update(Long id, String program, int yearOfStudy) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
        student.setProgram(program);
        student.setYearOfStudy(yearOfStudy);
        return studentRepository.save(student);
    }

    /** Deactivate (soft-delete) a student. */
    public void deactivate(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
        student.getUser().setActive(false);
        studentRepository.save(student);
    }

    /** Authenticate student login. */
    @Transactional(readOnly = true)
    public Optional<Student> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password) && u.isActive())
                .flatMap(u -> studentRepository.findByUserId(u.getId()));
    }

    // ---------- helpers ----------

    private String generateStudentNumber() {
        long count = studentRepository.count() + 1;
        return String.format("STU%05d", count);
    }
}
