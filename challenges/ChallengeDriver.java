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
    System.out.println("==================================\n"  
            + "=====  CODINGBAT CHALLENGES  =====\n"
            +  "==================================\n");
    CodingBat bat = new CodingBat();
    //diff21
    bat.displayDiff21Header();
    System.out.println(bat.diff21(4));
    System.out.println(bat.diff21(21));
    System.out.println(bat.diff21(30));
    System.out.println();
    //sumDouble
    bat.displaySumDoubleHeader();
    System.out.println(bat.sumDouble(7,3));
    System.out.println(bat.sumDouble(8, 8));
    System.out.println(bat.sumDouble(25,40));
    System.out.println();
    
    bat.displaydoubleXHeader();
    bat.doubleX("cxxe");
    bat.doubleX("axanXXe");
    bat.doubleX("XbxxWwxx");
    bat.doubleX("jXXcdeXw");
    System.out.println();
    
    bat.displayFrontTimesHeader();
    System.out.println(bat.frontTimes("ChaChing", 4));
    System.out.println(bat.frontTimes("Flamingo", 2));
    System.out.println(bat.frontTimes("Go", 5));
  }

}