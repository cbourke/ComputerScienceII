# Computer Science II
## Assignment 2 - Project Phase II
## Class Hierarchy Design & Unit Testing
---

# Introduction

In the previous phase you began initial work to support the sales
management subsystem. In this iteration, you will design your class hierarchy
and relate and extend your existing classes to support the application.
You will add functionality to be able to compute the necessary values to
support the core functionality of the system.  You will implement formal
JUnit testing suites to ensure your design is sound and implementations are
correct.

## Design & Functionality

As a first step you'll need to update your previous classes and/or create
new classes to represent the entities to support the project.  You'll need
to implement appropriate inheritance.  

  - Common functionality should be placed in superclasses
  - Specialized data and functionality should be overridden in the subclasses
  - Use `interface`s and `abstract` classes appropriately
  - Add method(s) to support the core functionality of the application
  - Override standard methods (such as `toString()`) in anticipation of
    generating your reports (next phase)

You have flexibility in how you design and implement this phase of
the project. However, you must use good OOP practices. You should
non-trivially demonstrate the proper use of the four major principles:
inheritance, abstraction, encapsulation, and polymorphism. When thinking
of your design, keep the following in mind.

-   What should the public and private interface of each of the classes
    be? Don't make them simple data containers--what methods (behavior
    or services) should each class provide?

-   Think about the state and methods that are common and/or dissimilar
    in each of your objects. What would be an appropriate use of
    inheritance and which methods/state are specific to subclasses?
    What, if anything should the subclasses define or override?

-   What classes should own (via composition or some other method)
    instances of other classes? How are complex relationships made
    between objects?

-   Think about how to utilize polymorphic behavior to simplify your
    code. You should not have to handle similar objects in a dissimilar
    manner if you have properly defined a common public interface.

Object-oriented design is fundamentally different from a top-down
procedural style approach that you may be used to. Rather than breaking
a problem down into sub-parts, we instead do a bottom-up design. We
*first* identify the entities and design classes that can be used as the
building blocks to implement a larger application. You are highly
encouraged to completely understand the problem statement and have a
good prototype design on paper before you write a single line of code.

## Testing Suites

To encourage good design and to verify that your implementations are correct
you will implement several JUnit testing suites.

  - Your test suites will have at least one method per type of item
  - You should implement test cases described below, but the details are
    left to you.
  - Starter code is provided in the `EntityTests` file

Another test suite will include at least 2 sales

  - One sale must consist of **at least 2** items
  - The other must consist of **at least 3** items
  - All types of items *must* be represented
  - You may *reuse* the values/implementations in the entity test suite
  - Starter code is provided in the `SalesTests` file

## Full Examples

Throughout, we will assume there is a sale identified in `Sales.csv`
with the UUID `a82e5f91-3c74-4b0d-9e26-f1a7c8d53b40` (processing this
file is done in the *next phase*).

### Products

#### New

Consider an item represented by the following line:

`7a9e2c41-6d83-4f15-a2b7-9c5e1d8f3046,PN,PlayStation 5 Digital Edition,399.99`

Suppose a customer purchases one of these items on a sale which
would look like:

`a82e5f91-3c74-4b0d-9e26-f1a7c8d53b40,7a9e2c41-6d83-4f15-a2b7-9c5e1d8f3046,1`

in the `Sales.csv` file.  This is a new product and so the full
price of 399.99 is paid.  With
a 6.42% sales tax, taxes would be $399.99 \cdot 0.0642 = 25.679358$;
when rounded taxes come to 25.68 for a total of 425.67.

As another example, consider the following line:

`5f8b3d27-1c64-4a90-b2e5-7d9f6a3c1084,PN,Diet Mt Dew (20oz),1.99`

Suppose a customer purchases 12 of these on a sale:

`a82e5f91-3c74-4b0d-9e26-f1a7c8d53b40,5f8b3d27-1c64-4a90-b2e5-7d9f6a3c1084,12`

Then the cost would be $1.99 \cdot 12 = 23.88$ with a tax total of
$23.88 \cdot 0.0642 = 1.53$ (rounded) for a total of 25.41

#### Used

Consider the same item as above, but given by the line

`7f3a9c2e-8b41-4d6f-a925-1c0e7b3d8f62,PU,PlayStation 5 Digital Edition,399.99`

which would make it a used product.  The original retail price was 399.99
but since it is used, the cost is now $399.99 \cdot .8 = 319.99$ (rounded).
Purchasing *one* of these items would give $319.92 \cdot .0642 = 20.5434864$
or 20.54 in taxes (rounded) for a total of $319.99 + 20.54 = 340.53$

#### Gift Card

Consider an item represented by the following line:

`a5f9d3c1-7e28-46b0-8d14-2c6a9f5e7038,PG,Robux`

This represents a gift card of Robux.  When on a sale, it will be accompanied
by the amount; for example:

`a82e5f91-3c74-4b0d-9e26-f1a7c8d53b40,a5f9d3c1-7e28-46b0-8d14-2c6a9f5e7038,50.00`

would be a $50 gift card which has 3.21 in taxes for a total of 53.21


### Services

Consider an item represented by the following line:

`4c9e2a71-6d83-45b0-a1f7-3e8c5d9b2046,SV,Console Repair,59.99`

This is a service that costs $59.99 per hour.  When on a sale, the
employee and the total
number of hours will be included, for example:

`a82e5f91-3c74-4b0d-9e26-f1a7c8d53b40,4c9e2a71-6d83-45b0-a1f7-3e8c5d9b2046,a7e4c209-6b15-43d8-9f72-0c5a1e8b6349,4.5`

where `a7e4c209-6b15-43d8-9f72-0c5a1e8b6349` is the UUID of the employee that
provided the service and it was billed at 4.5 hours.  The total would then be
$59.99 \cdot 4.5 = 269.955$ rounded to $269.96$ with a tax total of
$269.96 \cdot 0.042 = 11.33832$ rounded to 11.34 for a total of 281.30.


### Subscriptions

Consider an item represented by the following line:

`e4c8b271-9a53-4d60-bf12-6e3a7c5d9048,SB,Nintendo Power magazine,120.00`

This is a subscription that is $120 per year.  When sold, it will include
the start and end dates, for example:

`a82e5f91-3c74-4b0d-9e26-f1a7c8d53b40,e4c8b271-9a53-4d60-bf12-6e3a7c5d9048,2027-01-15,2027-09-01`

Which is from January 1st, 2027 to September 1st 2027; there are 230 days
between these two dates (inclusive) so the cost is $120 \cdot \frac{230}{365} = 75.6164$
or 75.62 rounded with no taxes.

### Sale Totals

If, on one sale, all of the above items were purchased, it would have a total
of 1,139.44 with 62.30 in taxes for a total of 1,201.74.  However, if the
sale were to an employee the end total would be $1201.74 \cdot .95 = 1141.65$;
if it were to a Gold customer, it would be $1201.74 \cdot .90 = 1081.57$



# Artifacts -- What you need to hand in

-   Both JUnit test suite classes must be in the
    `com.bgi` package

-   You must follow the instructions for how to build your project as a
    single JAR file in Appendix B of the Project Overview document.
    Name your JAR file `Project.jar`

-   In addition, you will be writing a design document. The first draft
    of this document is due 1 week prior to this assignment.  A *sketch*
    of your class hierarchy is **required** (this will later be
    replaced with a formal UML diagram).

# Common Errors

Some common errors that students have made on this and similar
assignments in the past that you should avoid:

-   Design should come *first*--be sure to have a well-thought out
    design of your objects and how they relate and interact with each
    other *before* coding.

    -   OOP requires more of a bottom-up design: your objects are your
        building blocks that you combine to create a program (this is in
        contrast with a procedural style which is top-down)

    -   Worry about the design of objects before you worry about how
        they are created.

    -   A good litmus test: if you were to delete your driver class, are
        your other objects still usable? Is it possible to port them
        over for some other use or another application and have them
        still work without knowledge of your driver program? If yes,
        then it is probably a good design; if no, then you may need to
        reconsider what you're doing.

-   Objects should be created via a constructor (or some other pattern);
    an object should not be responsible for parsing data files or
    connecting to a database to build itself (a Factory pattern is much
    more appropriate for this kind of functionality).

-   Classes (at least not all of them) should not be mere data
    containers: if there is some value of a class that depends on
    aggregating data based on its state, this should be done in some
    method, not done outside the class and a field set (violation of
    encapsulation--grouping of data with the methods that act on it). If
    a value is based on an object's state and that state is mutable,
    then the value should be recomputed based on the state it was in at
    the time that the value was asked for.

-   Classes should be designed as stand-alone, reusable objects. Design
    them so that they could be used if the application was changed to
    read from a database (rather than a file) or used in a larger
    Graphical User Interface program, or some other completely different
    framework.

# Rubric (100 Points Total)

Submissions are graded on the following criteria.

## Style (5 Points)

- Code is clean, well organized, and readable
- Identifier names are meaningful
- Whitespace is used appropriately
- Coding style is consistent
- No debugging or dead code remains

## Documentation (5 Points)

- All non-trivial classes and methods are documented
- Complex blocks of code are commented
- No unnecessary or development-style comments remain
- Code is otherwise self-documenting

## Design (60 Points)

- Classes are well designed, implemented, and used properly
- Encapsulation is properly applied:
  - Related data and functionality are grouped in appropriate classes
  - Each member field has an appropriate type
  - Each class properly models the entity it represents
  - Constructors are appropriately defined and used
  - Accessor and, where appropriate, mutator methods are properly
    implemented
- Abstraction is properly applied:
  - Classes have non-trivial methods and are not merely data containers
  - Using a class does not require knowledge of its internal state
- Inheritance is properly applied:
  - The hierarchy makes sense and is not over-engineered
- Polymorphism is properly applied:
  - At least one instance of polymorphic behavior is demonstrated

## Test Suite (30 Points)

- All required test cases are implemented
- All test cases run without errors and pass
- All test cases display the expected output
- Output is valid and well formatted
- The submitted JAR contains the required code and artifacts and runs
  properly on the grader
