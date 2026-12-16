package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void reversesStringForLeetCodeExample1() {
    char[] input = {'h', 'e', 'l', 'l', 'o'};
    T2.reverseString(input);
    assertThat(input).containsExactly('o', 'l', 'l', 'e', 'h');
  }

  @Test
  void reversesStringForLeetCodeExample2() {
    char[] input = {'H', 'a', 'n', 'n', 'a', 'h'};
    T2.reverseString(input);
    assertThat(input).containsExactly('h', 'a', 'n', 'n', 'a', 'H');
  }

  @Test
  void keepsSingleCharacterUnchanged() {
    char[] input = {'A'};
    T2.reverseString(input);
    assertThat(input).containsExactly('A');
  }
}
