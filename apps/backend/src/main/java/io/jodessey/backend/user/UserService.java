package io.jodessey.backend.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Note: spring does provide the @Transactional(readOnly = true)
 * but here we annotate all to avoid ambiguity about the boundary
 */
@Service
public class UserService {
    private final UserRepository repository;

    // We have a dependency, so we're going to put the constructor up here
    UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public User getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public Optional<User> findByEmail(Email email) {
        return repository.findByEmail(email);
    }

    @Transactional
    public User create(Email email) {
        if (repository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException();
        }
        return repository.save(new User(email));
    }

    @Transactional
    public void markEmailVerified(Long userId) {
        // Will have getById's error
        getById(userId).markEmailVerified();
    }

    @Transactional
    public void changeEmail(Long userId, Email newEmail) {
        if (repository.findByEmail(newEmail).isPresent()) {
            throw new EmailAlreadyExistsException();
        }
        // Will have getById's error
        getById(userId).changeEmail(newEmail);
    }

    // Transactional because delete should cascade to user identities
    @Transactional
    public void delete(Long userId) {
        // Choosing not to error on "no user", delete is idempotent
        // Spring 4.1.0 doesn't error on user not present
        repository.deleteById(userId);
    }
}
