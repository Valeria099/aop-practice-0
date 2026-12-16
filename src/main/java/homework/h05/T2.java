package homework.h05;

import java.util.Arrays;

// https://leetcode.com/problems/squares-of-a-sorted-array/submissions/2188088484
public class T2 {
  public static int[] sortedSquares(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
      nums[i] *= nums[i];
    }
    Arrays.sort(nums);
    return nums;
  }
}
