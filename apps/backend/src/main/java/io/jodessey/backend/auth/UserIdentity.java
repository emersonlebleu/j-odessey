package io.jodessey.backend.auth;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "user_identities")
class UserIdentity {
// `UserIdentity` is never used outside of this package. It's specifically for the auth service, so this is package-private.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuthProvider provider;

    private String providerUid;

    private String passwordHash;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    protected UserIdentity() {}

    private UserIdentity(Long userId, AuthProvider provider, String providerUid, String passwordHash) {
        this.userId = userId;
        this.provider = provider;
        this.providerUid = providerUid;
        this.passwordHash = passwordHash;
    }

    static UserIdentity local(Long userId, String passwordHash) {
        return new UserIdentity(userId, AuthProvider.LOCAL, null, passwordHash);
    }

    static UserIdentity google(Long userId, String providerUid) {
        return new UserIdentity(userId, AuthProvider.GOOGLE, providerUid, null);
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

    // Nothing here except password is mutable because changing any other one of these things would make it a new user identity.
    Long getId() { return id; }
    Long getUserId() { return userId; }
    AuthProvider getProvider() { return provider; }
    String getProviderUid() { return providerUid; }
    String getPasswordHash() { return passwordHash; }
    Instant getCreatedAt() { return createdAt; }
    Instant getUpdatedAt() { return updatedAt; }

    void changePassword(String passwordHash) {
        if (provider != AuthProvider.LOCAL) {
            // Our UI should not let us hit this but if we do, we want a readable error, not just a database-level error.
            throw new IllegalStateException("Only local providers have passwords");
        }
        this.passwordHash = passwordHash;
    }
}
