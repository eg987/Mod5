package java111.project5;

/**Represents an order with a shipping option available at tiered rates. Subclass of Order. Part of Part 2 of Project 5, Orders Application 
 * 
 * @author eg987
*/
public class ShipOrder extends Order{
    private boolean shipped;
    private double shippingCharge;
    private double grandTotal;
    
    /**
     * Default constructor for the ShippedOrder class.
     */
    public ShipOrder() {
    }
    
    /** Constructor with six params. Constructs a ShipOrder by first calling super constructor with first five params, and then setting shipping field.
     *
     * @param customerName    name of the customer placing the order
     * @param customerNumber  customer ID number
     * @param productName     name of the product ordered
     * @param quantityOrdered number of units ordered
     * @param unitPrice       price for a single unit of the product
     * @param shipped         true indicates order will be shipped
     */
    public ShipOrder(String customerName, int customerNumber,
            String productName, int quantityOrdered,
            double unitPrice, boolean shipping, boolean shipped) {
        super(customerName, customerNumber, productName, quantityOrdered,
                unitPrice);
        this.shipped = shipped;
    }
}
