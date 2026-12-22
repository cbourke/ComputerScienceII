# Computer Science II
## Assignment 3 - Project Phase III
## Summary & Detail Report
---

# Introduction

In the previous phase you began initial work to support the sales
management subsystem. In this iteration, you will continue to design
classes to support the application as well as modify
and extend your previous design to add functionality. You will
add functionality to load data for sales and produce several reports:

1. The first report will give a summary of *all* sales along with
   a few totals.

2. The second report will give a similar summary but for *each* store.

3. The final report will give details for each individual sale.

# Data Files

The data files for persons, stores, and sale items are the same as in
Phase I. Two new CSV data files are used in this phase to model sales
and items on each sale.  As before, you may assume that all data is valid and
properly formatted and all data files are named as specified.

## Sales Data File

Data for all sales is contained in the file `data/Sales.csv`. The
first line contains a header. Each subsequent line contains the following
data, separated by commas.

-   Sale UUID -- A UUID identifying the sale

-   Store UUID -- A UUID identifying the store the sale was made at corresponding
    to a store in the `Stores.csv` file

-   Customer UUID -- The UUID of the customer corresponding to the customer
    in the `Persons.csv` file

-   Salesperson UUID -- a UUID code of the salesperson corresponding to the
    person in the `Persons.csv` file

-   Sale date - the date of the sale (in the format `YYYY-MM-DD`)

An example is provided in our `data_example` directory.

## Invoice Items Data File

Data associating sales and the items on each sale is contained in the file
`data/SaleItems.csv`. The first line contains a header. Each subsequent line
contains the following data, separated by commas.

-   Sale UUID -- the UUID of the sale the item is on

-   Item UUID -- the UUID of the item.  

-   Depending on the type of item, the remaining number of tokens will vary.

    -   For new and used products, the last token will be for the quantity.

    -   For gift cards, the last token will be the amount of the gift card.

    -   For services, a UUID corresponding to the service person and
        the number of hours is provided.

    -   For subscriptions, the begin date and end date is provided in the same
        `YYYY-MM-DD` format

Any sale that appears in `Sales.csv` but has no records in `SaleItems.csv`
is still a valid (though empty) sale and should still be reported.  

Records in all files are not necessarily in any particular order.

## Output

Examples of all input files have been provided in the `data_example`
directory.  We have also included an example output in `output.txt`.
You don't need to match the formatting *exactly*, but you are required
to output *at least* as much information as our example does.  When you
output your report, it should output to the *standard output* **not**
to a file.  However, you are required include a copy of your output in
a file named `output.txt` in *your* `data` directory.

# Requirements

Your program will load the data from all the data files, construct (and
relate) instances of your objects, and produce the required reports and output
them to the standard output.

Formatting details are left up to you but your reports should be
readable and communicate enough information to verify that your code is
correct and that you've followed all requirements and specifications.
Your report ***needs to output at least as much information*** as the
grader's expected output. An example has been provided but you are free
to make it prettier, use alternate formatting, and are encouraged to
communicate even more details if you wish.

## Testing

You are expected to thoroughly test and debug your implementation using
your own test case(s). To ensure that you do, you are required to design
and turn in at least one non-trivial test case (CSV files, not formal
JUnit tests) to demonstrate your program was tested locally. You may **not**
copy ours (that will receive a zero).  Ultimately your application will be
tested on multiple test cases through the grader.  However, the grader is not
a sufficient testing tool for you to use; you don't have access to the test
cases, nor can you debug with respect to it.

# Artifacts -- What you need to hand in

-   Your program *must* be runnable from a class named
    `SalesReport.java` which *must* be in the package
    `com.bgi`

-   Your input/output test case files *must* be in a `data`
    directory in your project when you hand it in.

-   You must follow the instructions for how to build your project as a
    single JAR file in Appendix B of the Project Overview document.
    Name your JAR file `Project.jar`

-   In addition, you will be writing a design document. The first draft
    of this document is due 1 week prior to this assignment.

# Rubric (100 points total)

Grading will be based on the following items

Style (5)

  *  Clean, well-organized and readable code
  *  Meaningful identifier names
  *  Proper use of whitespace
  *  Consistent style
  *  No debugging or dead code remains

Documentation (5)

  *  Class and method-level documentation for all non-trivial methods
  *  Complex blocks of code are commented
  *  No unnecessary or development-style comments remain
  *  Code is otherwise self-documenting

Design (25)

* Classes are implemented and utilized properly
* Classes are well-designed
* Proper use of Encapsulation
  * Related functionality and data are properly grouped in associated classes
  * Each member field has an appropriate type
  * Each class properly models the entity it represents
  * Constructors are appropriately defined and used
  * Accessor (and maybe mutator) methods are properly implemented
* Proper use of Abstraction
  * Classes have non-trivial methods and are not just data containers
  * Use of a class does not require knowledge of its internal state
* Design principles are adhered to including:
  * Single Responsibility Principle

Correctness (50)

  *  Submitted JAR must contain code and artifacts and properly run on the grader
  *  All test cases properly execute and display correct output
  *  Output is valid and well-formatted

Test Case(s) (15)

  *  A valid, non-trivial test case has been submitted with the correct file names, is well-formatted and correctly executed

Bonus/Honors Items (10 each)

  *  Summary report prints in order of sales total (highest to lowest) *and*
     company summary report prints in order of company name
  *  Test Case submitted 1 week prior to due date
