package homework.h09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void checksCandiesForLeetCodeExample1() {
    assertThat(T2.kidsWithCandies(new int[] {2, 3, 5, 1, 3}, 3))
        .containsExactly(true, true, true, false, true);
  }

  @Test
  void checksCandiesForLeetCodeExample2() {
    assertThat(T2.kidsWithCandies(new int[] {4, 2, 1, 1, 2}, 1))
        .containsExactly(true, false, false, false, false);
  }

  @Test
  void checksCandiesForLeetCodeExample3() {
    assertThat(T2.kidsWithCandies(new int[] {12, 1, 12}, 10))
        .containsExactly(true, false, true);
  }
}
