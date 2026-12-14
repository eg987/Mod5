package java111.project5;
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
    int quanityOrdered;
    double unitPrice;
  
  /**default constrctor for Order class */
  public Order() {
  }
  
  /**constructor with paramaters for Order's instance variables 
   * * @param customerName   name of the customer placing the order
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
                  this.quanityOrdered = quantityOrdered;
                  this.unitPrice = unitPrice; }
  
  
  
  
  
  
  
}
