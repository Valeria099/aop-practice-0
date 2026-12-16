package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void findsMajorityElementForLeetCodeExample1() {
    assertThat(T2.majorityElement(new int[] {3, 2, 3})).isEqualTo(3);
  }

  @Test
  void findsMajorityElementForLeetCodeExample2() {
    assertThat(T2.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2})).isEqualTo(2);
  }

  @Test
  void findsMajorityElementForSingleElementArray() {
    assertThat(T2.majorityElement(new int[] {1})).isEqualTo(1);
  }
}
