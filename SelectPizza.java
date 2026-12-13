package java111.project5;

/**
 * Handles prompting user (and taking input) to determine pizza's size. Outputs
 * corresponding message.
 * part of Pizza App Part 1 of Project 5
 * 
 * @author eg987
 */
public class SelectPizza {
    /**
     * Prompts user to select pizza size, and converts input. Ouputs corresponding
     * message.
     * 
     * @throws Exception if an input/output error occurs while reading or
     *                   processing user input
     */
    public void processSelection()
            // throws IO exception as guard/headsup for potential issues bc taking keyboard
            // input from System.in.read()
            throws Exception {
        // 1: declare/init local vars
        // for letter input to indicate size
        char selection;
        // where choice will be stored as String
        String choice = "";
        // var for index field, eventually passed to PizzaChoice part of app
        int index = 0;
        // 2: print prompt
        System.out.print("Select a pizza size "
                + "(Type 1 for S, 2 for M, 3 for L, 4 for X): ");
        // 3: read input, save as local var
        selection = (char) System.in.read();
        // 4: concats choice, makes a String
        choice = choice + selection;
        // 5: converts number to fit with a 0-based index
        index = Integer.parseInt(choice) - 1;

        // 6; instantiates a PizzaChoice obj with index field set as this.index var
        // value
        PizzaChoice thisChoice = new PizzaChoice(index);
        // 7. outputs corresponding PizzaChoice message
        System.out.println(thisChoice);
    }

}
