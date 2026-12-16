package homework.h05;

import java.util.Arrays;

// https://leetcode.com
public class T1 {
  public static int maxProductDifference(int[] nums) {
    Arrays.sort(nums);
    return (nums[nums.length - 1] * nums[nums.length - 2]) - (nums[0] * nums[1]);
  }
}
