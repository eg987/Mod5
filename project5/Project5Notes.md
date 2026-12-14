 ## FORMAT CURRENCY
 1) instance variable = private NumberFormat: 
 2) instantiate it: private NumberFormat formatter = NumberFormat.getCurrencyInstance();
 3) method using 
  public String toString() {
      double var10001 = this.prices[this.index];
      return "The price is " + this.formatter.format(var10001);}

ShippedOrder make sure your 6-parameter constructor calls
  method(......)
      super(customerName, customerNumber, productName, quantityOrdered, unitPrice);
      this.shipping = shipping;