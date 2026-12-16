package homework.h06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void returnsTrueForValidPalindromeWithPunctuation() {
    assertThat(T2.isPalindrome("A man, a plan, a canal: Panama")).isTrue();
  }

  @Test
  void returnsFalseForNonPalindrome() {
    assertThat(T2.isPalindrome("race a car")).isFalse();
  }

  @Test
  void returnsTrueForBlankString() {
    assertThat(T2.isPalindrome(" ")).isTrue();
  }
}
