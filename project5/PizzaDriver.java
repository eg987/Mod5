package java111.project5;
/**
 * Driver for Part 1 of Project 5, Launches Pizza Application
 * Compiled and Run using the commands: 
 * javac -classpath classes -d classes src/java111/project5/*.java OR [./compile5.sh] 
 * 
 *   and 
 * java -cp classes java111.project5.PizzaDriver OR [./run5.sh PizzaDriver] 
 * 
 * @author eg987
 */
public class PizzaDriver {

    /**
     * Creates a SelectPizza object and calls the method processSelection() to
     * prompt the user and display information about chosen pizza size.
     * 
     * @param args command line arguments (not used)
     * @throws Exception if an input/output error occurs while reading or
     *                   processing user input
     */
    public static void main(String[] args)
            throws Exception {

        SelectPizza thisPizza = new SelectPizza();
        thisPizza.processSelection();
    }
}
