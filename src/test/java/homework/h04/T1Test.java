package homework.h04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void calculatesDistanceForLeetCodeExample1() {
    assertThat(T1.hammingDistance(1, 4)).isEqualTo(2);
  }

  @Test
  void calculatesDistanceForLeetCodeExample2() {
    assertThat(T1.hammingDistance(3, 1)).isEqualTo(1);
  }

  @Test
  void returnsZeroWhenNumbersAreEqual() {
    assertThat(T1.hammingDistance(7, 7)).isEqualTo(0);
  }
}
