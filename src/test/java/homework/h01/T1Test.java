package homework.h01;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void returnsDoubleForOddNumber() {
    assertThat(T1.smallestEvenMultiple(5)).isEqualTo(10);
  }

  @Test
  void returnsSameNumberForEvenNumber() {
    assertThat(T1.smallestEvenMultiple(6)).isEqualTo(6);
  }

  @Test
  void returnsTwoForOne() {
    assertThat(T1.smallestEvenMultiple(1)).isEqualTo(2);
  }

  @Test
  void worksForLargerOddNumber() {
    assertThat(T1.smallestEvenMultiple(15)).isEqualTo(30);
  }
}
