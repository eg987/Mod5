package java111.challenges;

/**
 * Class holding challenge solutions to Coding Bat problems.
 * 
 * @author eg987
 * 
 */
public class CodingBat {

    /**
     * diff21: Given an int n, return the absolute difference between n and 21,
     * except return double the absolute difference if n is over 21.
     * diff21(19) → 2, diff21(10) → 11, diff21(21) → 0
     * 
     * @param n integer to subtract from 21.
     * @return difference of absolute value of 21 - n, or 2 * that difference
     */
    public int diff21(int n) {
        System.out.print("diff21("+ n + "): ");
        int difference = Math.abs(21 - n);
        if (n > 21) {
            return (2 * difference);
        } else {
            return difference;
        }
    }

    /**
     * CodingBat WarmUp sumDouble
     * Given two int values, returns their sum. Unless the two values are the same,
     * then returns double their sum.
     * 
     * @param valueA first int
     * @param valueB second int
     * @return sum of the two params, or 2 * the sum of the params
     */
    public int sumDouble(int valueA, int valueB) {
        System.out.print("sumDouble(" + valueA + ", " + valueB + "): ");
        if (valueA == valueB) {
            return 2 * (valueA + valueB);
        } else {
            return (valueA + valueB);
        }
    }
    
    public void displayDiff21Header() {
        System.out.println("=======Challenge: diff21(n)=======\n"
                + "if n <= 21, returns the absolute difference of n and 21,\n"
                + "otherwise it returns double the difference of n and 21.");
        System.out.println("==================================");
    }
    
    public void displaySumDoubleHeader() {
        System.out.println("=======Challenge:sumDouble()=======\n"
                + "if values A and B are different, returns the sum of (A + B)\n"
                + "otherwise returns twice their sum.");
        System.out.println("==================================");
    }
}
