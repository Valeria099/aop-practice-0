package homework.h02;

// https://leetcode.com
public class T2 {
  public static int countOdds(int low, int high) {
    if (low % 2 != 0 || high % 2 != 0) {
      return (high - low) / 2 + 1;
    }
    return (high - low) / 2;
  }
}
