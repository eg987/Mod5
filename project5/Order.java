package java111.project5;

import java.text.NumberFormat;

/**Represents a customer order of one item. Acts as a superclass to 
 * ShippedOrder. Holds data for customer and product details. 
 * Calculates oder total. Overrides the toString() method to output 
 * order details. Part of Project 5 Part 2: Orders Application. 
 * 
 * @author eg987
*/
public class Order {
    String customerName;
    int customerNumber;
    String productName;
    int quantityOrdered;
    double unitPrice;
    private NumberFormat formatter = NumberFormat.getCurrencyInstance();

  /**default constrctor for Order class */
    public Order() {
    }

    /**constructor with paramaters for Order's instance variables 
     * @param customerName   name of the customer placing the order
     * @param customerNumber customer ID number
     * @param productName    name of product orderd
     * @param quantityOrdered number of units ordered
     * @param unitPrice      price for a single unit of the product
  */
    public Order(String customerName, int customerNumber, String productName,
                    int quantityOrdered, double unitPrice) {
                    this();
                    this.customerName = customerName;
                    this.customerNumber = customerNumber;
                    this.productName = productName;
                    this.quantityOrdered = quantityOrdered;
                    this.unitPrice = unitPrice; }
    /**
     * Calculates the total price of the order based on quantity ordered and 
     * unit price.
     * 
     * @return calculated order total
     */
    public double calculateTotalPrice() {
    double orderTotal = quantityOrdered * unitPrice;
    return orderTotal;
    }
    /**returns a string detailing information about and total cost of a specific order  
   * 
   * @return string of order details
  */
    public String toString() {
    return //formatted msg
    "Customer: #" + customerNumber + ", " + customerName + "%n " + "ordered " 
            + quantityOrdered + " " + productName+ " for " 
            + formatter.format(unitPrice) + " each, for a total of " 
            + formatter.format(calculateTotalPrice());
    
    }
    /* 
    String nl = System.lineSeparator();
    return "Customer:  #" + customerNumber + ", " + customerName + nl
            + "Item Ordered: " + productName + nl
            + "Unit Price: " + formatter.format(unitPrice) + nl
            + "Quantity Ordered: " + quantityOrdered + nl
            + "Total: " + formatter.format(calculateTotal());}
}
  */

}
