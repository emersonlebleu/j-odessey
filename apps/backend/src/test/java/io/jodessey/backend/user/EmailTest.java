package io.jodessey.backend.user;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class EmailTest {
    @Test
    void lowercasesAndTrims() {
        assertThat(new Email(" A@B.com ").value())
                .isEqualTo("a@b.com");
    }

    @Test
    void equalsByValue() {
        assertThat(new Email("a@b.com")).isEqualTo(new Email("A@B.com"));
    }

    @Test
    void rejectsNull() {
        assertThatThrownBy(() -> new Email(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void rejectsMalformed() {
        assertThatThrownBy(() -> new Email("invalid-email-form")).isInstanceOf(IllegalArgumentException.class);
    }
}
