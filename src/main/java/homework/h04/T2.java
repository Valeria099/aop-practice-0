package homework.h04;

// https://leetcode.com
public class T2 {
  public static int findComplement(int num) {
    int todo = num;
    int bit = 1;
    while (todo > 0) {
      num = num ^ bit;
      bit = bit << 1;
      todo = todo >> 1;
    }
    return num;
  }
}
