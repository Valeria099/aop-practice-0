package homework.h10;

// https://leetcode.com
public class T1 {
  public static char kthCharacter(int k) {
    return (char) ('a' + Integer.bitCount(k - 1));
  }
}
