package com.tutorconnect.student;

import com.tutorconnect.user.User;
import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(unique = true)
    private String studentNumber;

    private String program;

    private int yearOfStudy;

    public Student() {}

    public Student(User user, String studentNumber, String program, int yearOfStudy) {
        this.user          = user;
        this.studentNumber = studentNumber;
        this.program       = program;
        this.yearOfStudy   = yearOfStudy;
    }

    public Long   getId()                       { return id; }
    public User   getUser()                     { return user; }
    public void   setUser(User v)               { this.user = v; }
    public String getStudentNumber()            { return studentNumber; }
    public void   setStudentNumber(String v)    { this.studentNumber = v; }
    public String getProgram()                  { return program; }
    public void   setProgram(String v)          { this.program = v; }
    public int    getYearOfStudy()              { return yearOfStudy; }
    public void   setYearOfStudy(int v)         { this.yearOfStudy = v; }

    public String getFullName() { return user != null ? user.getFullName() : ""; }
    public String getEmail()    { return user != null ? user.getEmail()    : ""; }
}
