package io.jodessey.backend.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

class UserTest {
    @Autowired
    User user;

    @Test
    void startsUnverified() {
        assertThat(new User(new Email("abby@example.com")).isEmailVerified()).isFalse();
    }

    @Test
    void markEmailVerifiedSetsFlag() {
        User user = new User(new Email("abby@example.com"));
        user.markEmailVerified();

        assertThat(user.isEmailVerified()).isTrue();
    }
    // changing an email brings verified back to false
    @Test
    void changeEmailResetsVerified() {
        User user = new User(new Email("abby@example.com"));
        user.markEmailVerified();

        user.changeEmail(new Email("abe@example.com"));
        assertThat(user.isEmailVerified()).isFalse();
    }

}
