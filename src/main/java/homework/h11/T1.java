package homework.h11;

// https://leetcode.com
public class T1 {
  public static int missingNumber(int[] nums) {
    int n = nums.length;
    int expectedSum = n * (n + 1) / 2;
    int actualSum = 0;
    for (int num : nums) {
      actualSum += num;
    }
    return expectedSum - actualSum;
  }
}
