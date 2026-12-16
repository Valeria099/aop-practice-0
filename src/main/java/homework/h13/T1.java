package homework.h13;

// https://leetcode.com
public class T1 {
  private static int badVersion = 1;

  static void setBadVersion(int version) {
    badVersion = version;
  }

  private static boolean isBadVersion(int version) {
    return version >= badVersion;
  }

  public static int firstBadVersion(int n) {
    int left = 1;
    int right = n;

    while (left < right) {
      int mid = left + (right - left) / 2;
      if (isBadVersion(mid)) {
        right = mid;
      } else {
        left = mid + 1;
      }
    }

    return left;
  }
}
