package io.jodessey.backend.user;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Email email;

    @Column(nullable = false)
    private boolean emailVerified;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    // Hibernate's constructor
    protected User() {}

    // Typical Constructor
    public User(Email email) {
        this.email = email;
        this.emailVerified = false;
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    // Public Methods

    public Long getId() { return id; }
    public Email getEmail() { return email; }
    public boolean isEmailVerified() { return emailVerified; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    // Once an email is verified, if it's unchanged, it should never be set back to false
    public void markEmailVerified() { this.emailVerified = true; }

    public void changeEmail(Email newEmail) {
        this.email = newEmail;
        this.emailVerified = false;
    }
}
