package homework.h02;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void countsOddsWhenBothBoundsAreOdd() {
    assertThat(T2.countOdds(3, 7)).isEqualTo(3);
  }

  @Test
  void countsOddsWhenBothBoundsAreEven() {
    assertThat(T2.countOdds(8, 10)).isEqualTo(1);
  }

  @Test
  void countsOddsWhenOneBoundIsOdd() {
    assertThat(T2.countOdds(4, 9)).isEqualTo(3);
  }

  @Test
  void returnsZeroWhenSingleEvenNumber() {
    assertThat(T2.countOdds(2, 2)).isEqualTo(0);
  }

  @Test
  void returnsOneWhenSingleOddNumber() {
    assertThat(T2.countOdds(5, 5)).isEqualTo(1);
  }
}
