package homework.h06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void returnsTrueForValidAnagram() {
    assertThat(T1.isAnagram("anagram", "nagaram")).isTrue();
  }

  @Test
  void returnsFalseForNonAnagram() {
    assertThat(T1.isAnagram("rat", "car")).isFalse();
  }

  @Test
  void returnsFalseForDifferentLengths() {
    assertThat(T1.isAnagram("ab", "a")).isFalse();
  }
}
