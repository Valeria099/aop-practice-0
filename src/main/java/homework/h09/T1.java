package homework.h09;

// https://leetcode.com
public class T1 {
  public static int numIdenticalPairs(int[] nums) {
    int count = 0;
    int[] freq = new int[101];
    for (int num : nums) {
      count += freq[num];
      freq[num]++;
    }
    return count;
  }
}
