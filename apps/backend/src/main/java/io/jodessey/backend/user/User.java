package io.jodessey.backend.user;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Locale;
import java.util.Objects;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private boolean emailVerified;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    // Hibernate's constructor
    protected User() {}

    // Typical Constructor
    public User(String email) {
        this.email = normalizeEmail(email);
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
    public String getEmail() { return email; }
    public boolean isEmailVerified() { return emailVerified; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    // Once an email is verified, if it's unchanged, it should never be set back to false
    public void markEmailVerified() { this.emailVerified = true; }

    public void changeEmail(String newEmail) {
        this.email = normalizeEmail(newEmail);
        this.emailVerified = false;
    }

    // Private Methods
    private static String normalizeEmail(String email) {
        Objects.requireNonNull(email, "email must not be null");
        // There aren't any email providers for which the case is sensitive so we're normalizing
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
