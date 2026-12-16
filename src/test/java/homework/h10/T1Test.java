package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void returnsCharacterForLeetCodeExample1() {
    assertThat(T1.kthCharacter(5)).isEqualTo('b');
  }

  @Test
  void returnsCharacterForLeetCodeExample2() {
    assertThat(T1.kthCharacter(10)).isEqualTo('c');
  }

  @Test
  void returnsFirstCharacterForOne() {
    assertThat(T1.kthCharacter(1)).isEqualTo('a');
  }
}
