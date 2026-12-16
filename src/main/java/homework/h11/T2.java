package homework.h11;

// https://leetcode.com/problems/majority-element/submissions/2188097506
public class T2 {
  public static int majorityElement(int[] nums) {
    int candidate = 0;
    int count = 0;
    for (int num : nums) {
      if (count == 0) {
        candidate = num;
      }
      count += (num == candidate) ? 1 : -1;
    }
    return candidate;
  }
}
