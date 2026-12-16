package homework.h07;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void countsStepsForLeetCodeExample1() {
    assertThat(T2.numberOfSteps(14)).isEqualTo(6);
  }

  @Test
  void countsStepsForLeetCodeExample2() {
    assertThat(T2.numberOfSteps(8)).isEqualTo(4);
  }

  @Test
  void countsStepsForLeetCodeExample3() {
    assertThat(T2.numberOfSteps(123)).isEqualTo(12);
  }

  @Test
  void returnsZeroForZero() {
    assertThat(T2.numberOfSteps(0)).isEqualTo(0);
  }
}
