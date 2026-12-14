# Project 5 Design

## OBJECTIVE: 
Create a packaged Java application that processes purchase orders, uses inheritance, and includes Javadoc documentation for the project classes and methods. 

## OVERVIEW: 
This project will focus on more advanced inheritance and polymorphism, packaging Java class files, and adding good documentation to the source code.

## OUTCOMES: 
* Package Java project files and organize code correctly.
* Use constructors, inheritance, and method overriding appropriately.
* Document code using Javadoc.
* Write code that meets specified standards.


## PART 1
### GOAL: package an existing application
### REQUIREMENTS:
-files include PizzaChoice.java, PizzaDriver.java, SelectPizza.java
-Add the correct code to these files so that they are part of the java111.project5 package.
-Add javadoc comments to all the classes and methods.
-Compile and run this application. The class to run is the PizzaDriver class.
-In the javadoc comment for the class PizzaDriver include the commands you used to compile and run this application.

## Part 2: 
### GOAL: create purchase orders then process them (no user interaction required)

### REQUIREMENTS:
-All classes for this part of the project must be packaged in the java111.project5 package.
-All classes and methods in the entire project must have proper javadoc comments.

-Create a class that performs order processing for an item.

-This class needs to know a customer name, customer number, product name, quantity ordered, and unit price.
-The class needs to calculate the total price and to display the order (use a toString() method here).
-This class should have a constructor that has a parameter for each instance variable.
Create a class that subclasses the first class.

-This class will include a shipping indicator (a boolean indicating whether the order should be shipped to the customer).
-This class overrides the calculate method from the superclass:
-This method first calls on the superclass method to perform the basic calculations. It then adds the shipping charge calculation.
-This class will also have a constructor with a parameter for each instance variable of the superclass and for the shipping indicator of this class. It will call the superclass constructor and pass all the relevant data to it and then set the shipping charge if the shipping indicator is true.

-This is how to calculate the shipping charge:

If quantity ordered is 1-3, the charge is $1.50
If quantity ordered is 4-6, the charge is $3.00
If quantity ordered is 7-9, the charge is $6.00
If quantity ordered is 10 or more, the charge is $7.00
(See below for sample output.)

-Create a class for processing orders with these features:

--An ArrayList instance variable that will hold orders.
--A run() method that calls the other OrderProcessing methods.
--A method that instantiates several objects from the superclass and the subclass and adds them to the ArrayList. Populate each object using the constructor.
--A method that loops through the ArrayList of orders and displays the order report.
Create a Test Drive/Launcher class that instantiates an object from the OrderProcessing class and calls the run method.


### OTHER:
1) format prices, 
2a) Javadoc: Be sure to properly document every class, method, constructor, etc., in your project with thorough javadoc comments. Remember to include @param, @return, @throws or @exception, and @author, where appropriate.

2b) Generate the javadoc site and include a screenshot in your submission showing the successful run of the javadoc command. Include a screenshot of at least one of the generated javadoc pages.

### RUBRIC
*Code uses only techniques shown in class.
*Program meets all specifications and requirements described in the instructions.
*Code is committed regularly with clear, meaningful commit messages that reflect progress.
*Code follows all relevant course coding standards.
*Code uses constants rather than "hard-coding" values.
*Program contains small, single-purpose methods.
*All currency is properly formatted to the penny: $40.00.
*All classes and methods are thorouhgly documented with proper javadoc, including @param, @return, and @throws when applicable.







#### Part 1

[]-add package java111.project5 to all files

[]-add Javadoc comments to all classes and methods

[]	-include commands to compile and run used in Pizza Driver class comment

[]-compile and run app with proj5 compiler (PizzaDriver)



#### Part 2 Checklist

[]-add package java.project5 to all files

[]-add Javadoc comments to all classes and methods

[] - tests for all calculations and output methods in each class:
    [x] Order Class
    [] Shipped Order
    [] OrderProcessing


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
\_OrderProcessing
\_OrdersLauncher

#### Tests Needed

#### Part 1

#### Part 2

From Order class: calculateTotalPrice(), toString()

From ShippedOrder: calculateTotalPrice(); calculateShippingCharge() AND/OR calculateShippingCharge(quantityOrdered);

From OrderProcessing class: display():

From OrdersLauncher: n/a





Order class: performs order processing for an item

KNOWS: String customerName, int customerNumber, String productName, int quantityOrdered, double unitPrice;



DOES: calculateTotalPrice(), toString()\[used to display order], constructor default, AND (one with a param for each instance var)



Tests needed: calculateTotalPrice(), toString()\* make sure to format currency, \~constructors?



ShippedOrder class extends Order

;KNOWS: Boolean shipping, 



DOES:

* overrides calculateTotalPrice() { return super.calculateTotalPrice + 	shippingCharge}; 
* constructor (default AND one with a param for each instance var, 	including shipping)
* \*note constructor with params (calls super(5params); boolean shipping; if shipping = true: 	shippingCharge= calculateShippingCharge()
* calculateShippingCharge() OR calculateShippingCharge(quantityOrdered) made into separate method{ 

	if (quantityOrdered >= 1 && quantityOrdered <= 3) {

		shippingCharge = 1.50}

	//could probably just have <= 6

	else if quantityOrdered >= 4 && quantityOrdered <= 6 {

		shippingCharge = 3.00

	else if quantityOrdered >= 7 && quantityOrdered <= 9 {

		shippingCharge = 6.00

	else if  quantityOrdered >= 10 {

		shippingCharge = 7.00}

	else {

	shippingCharge = 0;

}	

or can write like this, make sure quantity is int and do do <1 check 
if (quantityOrdered < 1) {
    // checks for 0 or negative
} else if (quantityOrdered <= 3) {
    // 1 to 3
} else if (quantityOrdered <= 6) {
    // 4 to 6
} else if (quantityOrdered <= 9) {
    // 7 to 9
} else {
    // 10 or more
}




OrderProcessing class

KNOWS: ArrayList to hold orders

DOES: 

* run()- calls other OrderProcessing methods
* createOrders() - instantiates several objects from superclass Order and subclass ShippedOrder, adds items to the ArrayList (populate each obj using constructor with params)
* display() - loops through ArrayList of orders objects to display report





OrderLauncher

\-test drive class to create a OrderProcessing item and calls run()







