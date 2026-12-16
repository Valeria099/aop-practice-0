package homework.h05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void squaresAndSortsLeetCodeExample1() {
    assertThat(T2.sortedSquares(new int[] {-4, -1, 0, 3, 10}))
        .containsExactly(0, 1, 9, 16, 100);
  }

  @Test
  void squaresAndSortsLeetCodeExample2() {
    assertThat(T2.sortedSquares(new int[] {-7, -3, 2, 3, 11}))
        .containsExactly(4, 9, 9, 49, 121);
  }

  @Test
  void worksWithAllNegativeNumbers() {
    assertThat(T2.sortedSquares(new int[] {-5, -3, -1}))
        .containsExactly(1, 9, 25);
  }
}
