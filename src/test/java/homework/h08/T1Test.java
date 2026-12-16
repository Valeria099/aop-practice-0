package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void findsMaxConsecutiveOnesForLeetCodeExample1() {
    assertThat(T1.findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1})).isEqualTo(3);
  }

  @Test
  void findsMaxConsecutiveOnesForLeetCodeExample2() {
    assertThat(T1.findMaxConsecutiveOnes(new int[] {1, 0, 1, 1, 0, 1})).isEqualTo(2);
  }

  @Test
  void returnsZeroWhenNoOnesPresent() {
    assertThat(T1.findMaxConsecutiveOnes(new int[] {0, 0, 0})).isEqualTo(0);
  }
}
