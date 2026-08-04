package io.jodessey.backend.user;

import io.jodessey.backend.AbstractIntegrationTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserServiceTest extends AbstractIntegrationTest {

    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @AfterEach
    void cleanUp() {
        userRepository.deleteAllInBatch();
    }

    @Test
    void savesAndFindsByEmailIgnoringCase() {
        userService.create(new Email("Abby@Example.com"));

        assertThat(userService.findByEmail(new Email("abby@example.com"))).isPresent();
    }

    @Test
    void getByIdThrowsWhenNotFound() {
        assertThatThrownBy(() -> userService.getById(9999L)).isInstanceOf(UserNotFoundException.class);
    }

    @Test
    void createRejectsDuplicateEmail() {
        userService.create(new Email("dupe@example.com"));

        assertThatThrownBy(() -> userService.create(new Email("Dupe@Example.com")))
                .isInstanceOf(EmailAlreadyExistsException.class);
    }

    @Test
    void changeEmailRejectsDuplicateEmail() {
        userService.create(new Email("abe@example.com"));
        User user = userService.create(new Email("abby@example.com"));

        assertThatThrownBy(() -> userService.changeEmail(user.getId(), new Email("abe@example.com")))
            .isInstanceOf(EmailAlreadyExistsException.class);
    }

    @Test
    void changeEmailPersists() {
        User user = userService.create(new Email("abby@example.com"));
        userService.changeEmail(user.getId(), new Email("abe@example.com"));

        assertThat(userService.getById(user.getId()).getEmail()).isEqualTo(new Email("abe@example.com"));
    }

    @Test
    void markEmailVerifiedPersists() {
        User user = userService.create(new Email("abby@example.com"));
        userService.markEmailVerified(user.getId());

        assertThat(userService.getById(user.getId()).isEmailVerified()).isTrue();
    }
}
