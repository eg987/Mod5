package java111.challenges;

/**
 * Class holding challenge solutions to Coding Bat problems.
 * 
 * @author eg987
 * 
 */
public class CodingBat {

    /**
     * Challenge diff21: Given an int n, return the absolute difference between n
     * and 21,
     * except return double the absolute difference if n is over 21.
     * diff21(19) → 2, diff21(10) → 11, diff21(21) → 0
     * 
     * @param n integer to subtract from 21.
     * @return difference of absolute value of 21 - n, or 2 * that difference
     */
    public int diff21(int n) {
        System.out.print("diff21(" + n + "): ");
        int difference = Math.abs(21 - n);
        if (n > 21) {
            return (2 * difference);
        } else {
            return difference;
        }
    }

    /**
     * Challenge CodingBat WarmUp sumDouble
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

    /**
     * Challenge: Given a string and a non-negative int n, (we'll say that the front
     * of the string is the first 3 chars, or whatever is there if the string is
     * less than length 3). Return n copies of the front;
     * 
     * @param str a string of chars
     * @param n   an int indicating the number of copies of the front 1-3 chars
     *            returned
     * @return the front section of the String str, repeated n times.
     */
    public String frontTimes(String str, int n) {
        String input = str;
        if (n > 0) {
            if (input.length() >= 3) {
                return input.substring(0, 2);
            } else if (input.length() > 0) {
                int index2 = input.length();
                String substring = input.substring(0, (index2));
                return (substring.repeat(n));
            } else {
                return "Not enough letters in the String :(. Try again.";
            }
        } else {
            return "n must be greater than 0";
        }
    }

    /**
     * Challenge: Given a string, return true if the first instance of "x" in the
     * string is immediately followed by another "x". Outputs corresponding results
     * in the treminal before returning true/false.
     * 
     * @param str a string containing multiple "x"s
     * @return true if the first instance of the char "x" or "X" is immediately
     *         followed by another "x" or "X"
     */
    boolean doubleX(String str) {
        String input = str; // get param,
        input = input.toLowerCase(); // put all chars to lowercase
        int xIndexZero = input.indexOf("x"); // find first instance of "x" in string
        char target = 'x';
        char nextLetter = input.charAt(xIndexZero + 1);
        if (nextLetter == target) {
            System.out.print(input + ": Double 'xx' found starting at index #" + xIndexZero + ": 'x");
            System.out.println((char) (nextLetter) + "'.");

            return true; // debug line
        } else {
            System.out.println(input + ": No double 'xx' found. First x starting at index #" + xIndexZero
                    + " is not followed by another 'x'. ");
            // debug line
            return false;

        }

    }

    /** Outputs a header for the diff21() method */
    public void displayDiff21Header() {
        System.out.println("=======Challenge: diff21(n)=======\n"
                + "if n <= 21, returns the absolute difference of n and 21,\n"
                + "otherwise it returns double the difference of n and 21.");
        System.out.println("==================================");
    }

    /** Outputs a header for sumDouble() method */
    public void displaySumDoubleHeader() {
        System.out.println("======Challenge: sumDouble()======\n"
                + "if values A and B are different, returns the sum of (A + B)\n"
                + "otherwise returns twice their sum.");
        System.out.println("==================================");
    }

    /** Outputs a header for the doubleX() method */
    public void displaydoubleXHeader() {
        System.out.println("========Challenge: doubleX========\n"
                + "Given a string, returns true if the first instance of 'x'/n"
                + "in the string is immediately followed by another 'x'.\n"
                + "Displays output for both true and false results.");
        System.out.println("==================================");
    }

    /** Outputs a header for the frontTimes() method */
    public void displayFrontTimesHeader() {
        System.out.println("======Challenge: frontTimes()======\n"
                + "Given a string, and a non-negative int n, Returns n copies of the 'front'\n"
                + "of the string the front of the string. (The front of the string is\n"
                + "considered to be the first <= 3 chars of the string");
        System.out.println("==================================");
    }
}