package homework.h13;

// https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/submissions/2218588525
public class T2 {
  public static int maximumCount(int[] nums) {
    int neg = 0;
    int pos = 0;
    for (int num : nums) {
      if (num < 0) {
        neg++;
      } else if (num > 0) {
        pos++;
      }
    }
    return Math.max(neg, pos);
  }
}
