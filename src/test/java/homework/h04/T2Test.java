package homework.h04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void findsComplementForLeetCodeExample1() {
    assertThat(T2.findComplement(5)).isEqualTo(2);
  }

  @Test
  void findsComplementForLeetCodeExample2() {
    assertThat(T2.findComplement(1)).isEqualTo(0);
  }

  @Test
  void findsComplementForSeven() {
    assertThat(T2.findComplement(7)).isEqualTo(0);
  }

  @Test
  void findsComplementForTen() {
    assertThat(T2.findComplement(10)).isEqualTo(5);
  }
}
