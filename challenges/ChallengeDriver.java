package java111.challenges;

/**
 * Driver for testing and running challenge code
 * 
 * @author eg987
 */

public class ChallengeDriver {
  /**
   * main method of ChallengeDriver
   * 
   * @param args commandline arguments (not used)
   */
  public static void main(String[] args) {
    //diff21 header
    System.out.println("=======Challenge: diff21(n)=======\n" 
    + "if n <= 21, returns the absolute difference of n and 21,\n" 
    + "otherwise it returns double the difference of n and 21.");
    System.out.println("==================================");
    CodingBat bat = new CodingBat();
    System.out.println(bat.diff21(4));
    System.out.println(bat.diff21(21));
    System.out.println(bat.diff21(30));
    //diff21 header
    System.out.println("=======Challenge: ()=======\n" 
    + "if \n" 
    + "otherwise .");
    System.out.println("==================================");
    
  }

}