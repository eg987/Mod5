package java111.project5;

/**
 * Tests for Part 2 Project 5
 * Compiled and Run using the commands: 
 *   javac -classpath classes -d classes src/java111/project5/*.java     OR [./compile5.sh] 
 *   
 *   and 
 * java -cp classes java111.project5.OrderTest OR [./run5.sh OrderTest] 
 * 
 * @author eg987
 */
public class OrderTest {
    public static void main(String[] args) {
        System.out.println("=====ORDER CLASS UNIT TESTS=====");
        Order order = new Order("Ada L.", 101, "Mechanical Pencil(s)", 4, 2.50);

        String expectedToString = "Customer #101: Ada L., ordered 4 Mechanical Pencil(s) for $2.50 each, for a total of $10.00";
        String actualToString = order.toString();
        double expectedPrice = 10.00;
        double actualPrice = order.calculateTotalPrice();

        if (expectedToString.equals(actualToString)) {
            System.out.println("PASS: toString() matched");
        } else {
            System.out.println("FAIL: toString() did not match");
            System.out.println("Expected: " + expectedToString);
            System.out.println("Actual:   " + actualToString);
        }
        
        if (expectedPrice == actualPrice) {
            System.out.println("PASS: calculateTotalPrice() matched");
        } else {
            System.out.println("FAIL: calculateTotalPrice() did not match");
            System.out.println("Expected: " + expectedPrice);
            System.out.println("Actual:   " + actualPrice);
        }
    }
}