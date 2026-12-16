package homework.h02;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void returnsTrueForNumberNotEndingWithZero() {
    assertThat(T1.isSameAfterReversals(526)).isTrue();
  }

  @Test
  void returnsFalseForNumberEndingWithZero() {
    assertThat(T1.isSameAfterReversals(1800)).isFalse();
  }

  @Test
  void returnsTrueForZero() {
    assertThat(T1.isSameAfterReversals(0)).isTrue();
  }

  @Test
  void returnsFalseForTen() {
    assertThat(T1.isSameAfterReversals(10)).isFalse();
  }
}
