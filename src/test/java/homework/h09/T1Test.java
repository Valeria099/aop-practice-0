package homework.h09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void countsGoodPairsForLeetCodeExample1() {
    assertThat(T1.numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3})).isEqualTo(4);
  }

  @Test
  void countsGoodPairsForLeetCodeExample2() {
    assertThat(T1.numIdenticalPairs(new int[] {1, 1, 1, 1})).isEqualTo(6);
  }

  @Test
  void returnsZeroWhenAllElementsAreUnique() {
    assertThat(T1.numIdenticalPairs(new int[] {1, 2, 3})).isEqualTo(0);
  }
}
