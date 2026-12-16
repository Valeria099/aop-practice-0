package homework.h06;

import java.util.Arrays;

// https://leetcode.com/problems/valid-anagram/submissions/2188089684
public class T1 {
  public static boolean isAnagram(String s, String t) {
    char[] sChars = s.toCharArray();
    char[] tChars = t.toCharArray();
    Arrays.sort(sChars);
    Arrays.sort(tChars);
    return Arrays.equals(sChars, tChars);
  }
}
