package java111.project5;

import java.text.*;
import java.util.*;

/**
 * Responsible for returning information about an individual pizza based on size
 * selected options selected.
 * 
 * @author eg987
 */
public class PizzaChoice {
    private char[] sizes = { 'S', 'M', 'L', 'X' };
    private double[] prices = { 6.99, 8.99, 12.50, 15.00 };
    private NumberFormat formatter = NumberFormat.getCurrencyInstance();
    private int index;

    /**
     * PizzaChoice constructor that sets object's index field based on choice
     * paramater (choice value gotten via SelectPizza processsSelection())
     * 
     * @param choice pizza choice index
     */
    public PizzaChoice(int choice) {
        index = choice;
    }

    /**
     * Gets the size character for the selected pizza.
     *
     * @return the pizza size character ('S', 'M', 'L', or 'X')
     */

    public char getSize() {
        return sizes[index];
    }

    /**
     * Gets the price for the selected pizza.
     *
     * @return the price of the selected pizza
     */

    public double getPrice() {
        return prices[index];
    }

    /**
     * Returns a formatted string describing the price of the selected pizza.
     * 
     * @return formatted price message for the selected pizza
     */
    public String toString() {
        return "The price is " + formatter.format(prices[index]);
    }
}
