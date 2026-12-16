package java111.challenges;

/**Class holding challenge solutions to Coding Bat problems.
 * @author eg987
 * 
 */
public class CodingBat {
  
  /** diff21: Given an int n,return the absolute difference between n and 21,
  * except return double the absolute difference if n is over 21.
   * diff21(19) → 2, diff21(10) → 11, diff21(21) → 0 
   * 
   * @param n integer to subtract from 21.
  */
  public int diff21(int n) {
  int difference = Math.abs(21 - n);
    if (n > 21) {
      return (2 * difference);
    }
    else {
      return difference;
    }
  }
}
