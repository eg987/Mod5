Project 5 Design

Create a packaged Java application that processes purchase orders, uses inheritance, and includes Javadoc documentation for the project classes and methods.





Goals

Part 1: package an existing application

Part 2: create purchase orders then process them (no user interaction required)



\*\*format prices, 













#### Part 1

[]-add package java111.project5 to all files

[]-add Javadoc comments to all classes and methods

[]	-include commands to compile and run used in Pizza Driver class comment

[]-compile and run app with proj5 compiler (PizzaDriver)



#### Part 2

[]-add package java.project5 to all files

[]-add Javadoc comments to all classes and methods



##### Classes

* []criteria: Program contains small, single-purpose methods.
* []All currency is properly formatted to the penny: $40.00.
* []comments for Javadoc in for all classes and methods, @param, @return, and @throws when applicable.
* []screenshots show scripts to compile/ scripts used are noted in comments
* []screenshot shows successful Javadoc execution, html pages
* []screenshot of successful test
* [] lines <80 chars

\_Order
  \_ShippedOrder
\_Processing
\_OrdersLauncher

#### Tests Needed

#### Part 1

#### Part 2

From Order class: calculateTotalPrice(), toString()

From ShippedOrder: calculateTotalPrice(); calculateShippingCharge() AND/OR calculateShippingCharge(quantityOrdered);

From Processing class: display():

From OrdersLauncher: n/a





Order class: performs order processing for an item

&#x09;KNOWS: String customerName, String productName, int 	quantityOrdered, double unitPrice;



&#x09;DOES: calculateTotalPrice, toString()\[used to display order], constructor default, AND (one with a param for each instance var)



&#x09;Tests needed: calculateTotalPrice(), toString()\* make sure to format currency, \~constructors?



ShippedOrder class extends Order

&#x09;KNOWS: Boolean shipping, 



&#x09;DOES:

* overrides calculateTotalPrice() { return super.calculateTotalPrice + 	shippingCharge}; 
* constructor (default AND one with a param for each instance var, 	including shipping)
* \*note constructor with params (calls this(); if shipping = true: 	shippingCharge= calculateShippingCharge()
* calculateShippingCharge() OR calculateShippingCharge(quantityOrdered) made into separate method{ 

&#x09;	if (1 <= quantityOrdered <= 3) {

&#x09;		shippingCharge = 1.50}

&#x09;	//could probably just have <= 6

&#x09;	else if ~~4 <=~~ quantityOrdered <= 6 {

&#x09;		shippingCharge = 3.00

&#x09;	else if ~~7 <=~~ quantityOrdered <= 9 {

&#x09;		shippingCharge = 6.00

&#x09;	else if  quantityOrdered <= 10 {

&#x09;		shippingCharge = 7.00}

&#x09;	else {

&#x09;	shippingCharge = 0;

&#x09;}	





Processing class

&#x09;KNOWS: ArrayList to hold orders

&#x09;DOES: 

* run()- calls other processing methods
* createOrders() - instantiates several objects from superclass Order and subclass ShippedOrder, adds items to the ArrayList (populate each obj using constructor with params)
* display() - loops through ArrayList of orders objects to display report





OrderLauncher

\-test drive class to create a processing item and calls run()







