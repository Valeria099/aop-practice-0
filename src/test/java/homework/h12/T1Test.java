package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void countsMismatchesForLeetCodeExample1() {
    assertThat(T1.heightChecker(new int[] {1, 1, 4, 2, 1, 3})).isEqualTo(3);
  }

  @Test
  void countsMismatchesForLeetCodeExample2() {
    assertThat(T1.heightChecker(new int[] {5, 1, 2, 3, 4})).isEqualTo(5);
  }

  @Test
  void returnsZeroWhenAlreadySorted() {
    assertThat(T1.heightChecker(new int[] {1, 2, 3, 4, 5})).isEqualTo(0);
  }
}
