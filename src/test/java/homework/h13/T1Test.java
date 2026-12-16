package homework.h13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {

  @Test
  void findsFirstBadVersionForLeetCodeExample1() {
    T1.setBadVersion(4);
    assertThat(T1.firstBadVersion(5)).isEqualTo(4);
  }

  @Test
  void findsFirstBadVersionForLeetCodeExample2() {
    T1.setBadVersion(1);
    assertThat(T1.firstBadVersion(1)).isEqualTo(1);
  }

  @Test
  void findsFirstBadVersionWhenItIsTheLastOne() {
    T1.setBadVersion(10);
    assertThat(T1.firstBadVersion(10)).isEqualTo(10);
  }
}
