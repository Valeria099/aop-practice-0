package homework.h03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void calculatesDifferenceForLeetCodeExample1() {
    assertThat(T2.differenceOfSums(10, 3)).isEqualTo(19);
  }

  @Test
  void calculatesDifferenceForLeetCodeExample2() {
    assertThat(T2.differenceOfSums(5, 6)).isEqualTo(15);
  }

  @Test
  void calculatesDifferenceForLeetCodeExample3() {
    assertThat(T2.differenceOfSums(5, 1)).isEqualTo(-15);
  }
}
