package homework.h10;

// https://leetcode.com/problems/reverse-string/submissions/2188096134
public class T2 {
  public static void reverseString(char[] s) {
    int left = 0, right = s.length - 1;
    while (left < right) {
      char temp = s[left];
      s[left++] = s[right];
      s[right--] = temp;
    }
  }
}
