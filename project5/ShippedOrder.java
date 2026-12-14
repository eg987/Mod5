package java111.project5;

/**Represents an order with a shipping option available at tiered rates. Subclass of Order. Part of Part 2 of Project 5, Orders Application 
 * 
 * @author eg987
*/
public class ShippedOrder extends Order{
    
    /**
     * Default constructor for the ShippedOrder class.
     */
    public ShippedOrder() {
    }
    
    /** Constructor with five params. Constructs a ShippedOrder with customer and product details.
     *
     * @param customerName    name of the customer placing the order
     * @param customerNumber  customer ID number
     * @param productName     name of the product ordered
     * @param quantityOrdered number of units ordered
     * @param unitPrice       price for a single unit of the product
     */
    public ShippedOrder(String customerName, int customerNumber,
                        String productName, int quantityOrdered,
                        double unitPrice) {
    }
}
