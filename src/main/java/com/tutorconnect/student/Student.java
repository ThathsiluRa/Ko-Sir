package com.tutorconnect.student;

import com.tutorconnect.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Student entity.
 * One-to-one relationship with User.
 * Author: Januka
 */
@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(unique = true)
    private String studentNumber;

    private String program;   // e.g. "Computer Science", "Mathematics"

    private int yearOfStudy;  // 1 – 4

    public Student(User user, String studentNumber, String program, int yearOfStudy) {
        this.user          = user;
        this.studentNumber = studentNumber;
        this.program       = program;
        this.yearOfStudy   = yearOfStudy;
    }

    // Convenience getter so controllers don't need to unwrap
    public String getFullName() {
        return user != null ? user.getFullName() : "";
    }

    public String getEmail() {
        return user != null ? user.getEmail() : "";
    }
}
