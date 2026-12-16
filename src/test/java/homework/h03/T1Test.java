package homework.h03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void calculatesAverageForLeetCodeExample1() {
    assertThat(T1.average(new int[] {4000, 3000, 1000, 2000})).isEqualTo(2500.0);
  }

  @Test
  void calculatesAverageForLeetCodeExample2() {
    assertThat(T1.average(new int[] {1000, 2000, 3000})).isEqualTo(2000.0);
  }

  @Test
  void calculatesAverageForUnsortedArray() {
    assertThat(T1.average(new int[] {6000, 5000, 4000, 3000, 2000, 1000})).isEqualTo(3500.0);
  }
}
