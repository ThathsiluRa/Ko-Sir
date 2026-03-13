package com.tutorconnect.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String username;

    @NotBlank
    @Column(nullable = false)
    private String password;

    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public User() {}

    public User(String username, String password, String email, String fullName, Role role) {
        this.username  = username;
        this.password  = password;
        this.email     = email;
        this.fullName  = fullName;
        this.role      = role;
    }

    public Long getId()                      { return id; }
    public String getUsername()              { return username; }
    public void   setUsername(String v)      { this.username = v; }
    public String getPassword()              { return password; }
    public void   setPassword(String v)      { this.password = v; }
    public String getEmail()                 { return email; }
    public void   setEmail(String v)         { this.email = v; }
    public String getFullName()              { return fullName; }
    public void   setFullName(String v)      { this.fullName = v; }
    public Role   getRole()                  { return role; }
    public void   setRole(Role v)            { this.role = v; }
    public boolean isActive()               { return active; }
    public void   setActive(boolean v)       { this.active = v; }
    public LocalDateTime getCreatedAt()      { return createdAt; }
}
