package homework.h13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void returnsMaxCountForLeetCodeExample1() {
    assertThat(T2.maximumCount(new int[] {-2, -1, -1, 1, 2, 3})).isEqualTo(3);
  }

  @Test
  void returnsMaxCountForLeetCodeExample2() {
    assertThat(T2.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2})).isEqualTo(3);
  }

  @Test
  void returnsMaxCountForLeetCodeExample3() {
    assertThat(T2.maximumCount(new int[] {5, 20, 66, 1314})).isEqualTo(4);
  }
}
