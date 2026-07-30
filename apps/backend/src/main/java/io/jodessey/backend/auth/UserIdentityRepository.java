package io.jodessey.backend.auth;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface UserIdentityRepository extends JpaRepository<UserIdentity,Long> {
    Optional<UserIdentity> findByUserIdAndProvider(Long userId, AuthProvider provider);
    Optional<UserIdentity> findByProviderAndProviderUid(AuthProvider provider, String providerUid);

}
