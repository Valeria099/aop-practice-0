package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class T2Test {

  @Test
  void countsPairsForLeetCodeExample1() {
    assertThat(T2.countPairs(List.of(-1, 1, 2, 3, 1), 2)).isEqualTo(3);
  }

  @Test
  void countsPairsForLeetCodeExample2() {
    assertThat(T2.countPairs(List.of(-6, 2, 5, -2, -7, -1, 3), -2)).isEqualTo(10);
  }

  @Test
  void returnsZeroWhenNoPairsMeetCondition() {
    assertThat(T2.countPairs(List.of(5, 6, 7), 10)).isEqualTo(0);
  }
}
