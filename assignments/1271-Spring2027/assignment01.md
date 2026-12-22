# Computer Science II
## Assignment 1 - Project Phase I
## Data Representation & EDI
---

# Introduction

Objects represent and model real-world entities. The *state* of an
object consists of the pieces of data that conceptually/semantically
define what that object is. It is often necessary to be able to transmit
objects between different systems which may use completely different
technology stacks. This is usually referred to as Electronic Data
Interchange (EDI) and is achieved by translating objects into a
platform-independent data format such as XML (Extensible Markup
Language) or JSON (JavaScript Object Notation) representations. Once
transferred, the data on the other end can then be translated into an
object in the second system. Different languages and frameworks have
their own terminology for this process (marshaling/unmarshalling,
serialization/deserialization, etc.).

The first phase of the project will focus on the design and
implementation of several Java classes to model the various entities in
the system. For the first phase, your classes may be simple data
containers. Full behavior, methods, and inheritance will be required in
Phase II and you are encouraged to plan ahead for any modifications that
you may need. Your classes will define, conceptually, what each of the
entities are (their data and types and accessor/mutator methods) as well
as provide means for creating and building instances of those entities.

You will also write a parser to process a collection of "flat" data
files containing data on entities in the old system and build instances
of each object. These "flat" files are all in a comma separated value
(CSV) format.  Finally, you will also implement functionality to serialize
your objects into either XML and/or JSON formats (so that data can be
transmitted to the subsystems other teams are building).  

# Data Files

Full examples of each of the following files have been
provided in the `data_example` directory of this repository. However, you will
also be required to develop your own non-trivial test case, **you may NOT use
ours**. In general,
you may assume that all data is valid and properly formatted and all
data files are named as specified. You should assume that all CSV data
files are located in a directory called `data` and output files should be
saved to the same directory.

## Persons Data File

Data pertaining to individual people on the system is stored in a CSV
file in `data/Persons.csv`. The format is as follows: the first
line will contain a header indicating the name of each field.  
Each subsequent line contains comma delimited data fields:

-   UUID - A [Universally Unique Identifier](https://en.wikipedia.org/wiki/Universally_unique_identifier)

-   Type -- a single character code indicating if the person is an employee (`E`),
    a Gold customer (`G`) or just a regular customer (`C`)

-   Name -- the person's name in a `lastName,firstName` format

-   Address -- the person's address in a `street,city,state,zip,country` format

-   Email Address(es) -- an (optional) list of email addresses. If there
    are multiple email addresses, they will be delimited by a comma

An example:

```text
uuid,type,lastName,firstName,street,city,state,zip,country,email(s)
8f3a2c91-7d4e-4b61-9a82-1c5e6f0b3d47,E,Bubblegum,Bonnibel,601 Lotheville Road,Savannah,GA,31405,US,bonnibel.bubblegum@reverbnation.com,bonnibel.bubblegum@salon.com
c21e7b54-9a63-4f08-bd15-6e2a3c8f7041,E,Fitzcarraldo,Malcolm,0 Havey Avenue,Cleveland,OH,44177,US,malcolm.fitzcarraldo@sbwire.com,malcolm.fitzcarraldo@vistaprint.com,malcolm.fitzcarraldo@gravatar.com,malcolm.fitzcarraldo@patch.com
5d9a1f83-2c76-4e50-a8b1-7f3d6c9e2045,E,Mertens,Finn,65337 Straubel Place,Muncie,IN,47306,US,finn.mertens@npr.org,finn.mertens@craigslist.org
a7e4c209-6b15-43d8-9f72-0c5a1e8b6349,E,Samson,Brock,81 Northport Avenue,Mobile,AL,36628,US,brock.samson@engadget.com,brock.samson@wisc.edu,brock.samson@google.es,brock.samson@google.pl
3b8f6d12-e951-4a73-bc04-2d7e9f1a5860,G,Venture,Dean,7 Sunbrook Center,Young America,MN,55551,US,dean.venture@elpais.com,dean.venture@unblog.fr,dean.venture@hugedomains.com
```

## Stores Data File

Data pertaining to each store on the system is stored in a CSV file in
`data/Stores.csv`. The format is as follows: the first line will
contain a header indicating the fields.  Each
subsequent line contains a comma delimited data fields:

-   UUID

-   Manager UUID -- the UUID of the employee who manages the store
    (as specified in the Persons data file)

-   Address -- the physical address of the store in the same format:
    `street,city,state,zip,country`

An example:

```text
uuid,managerUuid,street,city,state,zip,country
7a9e2c41-6d83-4f15-a2b7-9c5e1d8f3046,8f3a2c91-7d4e-4b61-9a82-1c5e6f0b3d47,2 Crest Line Way,New York City,NY,10184,US
b4d1f863-2a95-47c0-8e61-5f3b9d7a2048,c21e7b54-9a63-4f08-bd15-6e2a3c8f7041,438 Jenna Road,Huntsville,AL,35815,US
e2c7a519-8f34-4b60-9d12-3a6e5f8c7041,8f3a2c91-7d4e-4b61-9a82-1c5e6f0b3d47,9257 Maywood Junction,Phoenix,AZ,85099,US
5f8b3d27-1c64-4a90-b2e5-7d9f6a3c1084,5d9a1f83-2c76-4e50-a8b1-7f3d6c9e2045,1145 Transport Drive,Gainesville,FL,32605,US
c9a4e271-5b83-46d0-a1f7-2e8c6d9b5034,8f3a2c91-7d4e-4b61-9a82-1c5e6f0b3d47,180 Magdeline Plaza,Wichita,KS,67230,US
```

## Items Data File

Data pertaining to each available item (products, services, subscriptions)
is stored in a CSV file in `data/Items.csv`. The format is as follows:
the first line will contain a header.  Each subsequent line contains
comma delimited data fields that include:

-   UUID - unique to the item

-   Type - a 2 character code indicating the type of item (see below)

-   Name - a name/description of the item

Then, depending on the type of item there will be several other fields
each separated by a comma:

-   For new (`PN`) and used (`PU`) products: the retail cost per unit

-   For gift cards (`PG`): the field will be blank

-   For services (`SV`): the cost per hour

-   For subscriptions (`SB`): the annual fee

An example:

```text
uuid,type,name,cost
7a9e2c41-6d83-4f15-a2b7-9c5e1d8f3046,PN,PlayStation 5 Digital Edition,399.99
b4d1f863-2a95-47c0-8e61-5f3b9d7a2048,PN,Nintendo Switch Lite,199.99
e2c7a519-8f34-4b60-9d12-3a6e5f8c7041,PN,Splatoon 2 (Digital Copy),59.99
5f8b3d27-1c64-4a90-b2e5-7d9f6a3c1084,PN,Diet Mt Dew (20oz),1.99
c9a4e271-5b83-46d0-a1f7-2e8c6d9b5034,PG,Nintendo Digital Gold,
3d7a1f85-9c42-4e60-b8d3-6a5f2c9e1047,PG,Steam,
8c2e6b94-1d73-4a50-9f26-5b8d3e7c1042,PG,Android Store,
a5f9d3c1-7e28-46b0-8d14-2c6a9f5e7038,PG,Robux,
6e1b4a92-5d83-47c0-a9f6-3b2e8d1c7054,PU,Legend of Zelda (NES),24.50
f3c8a615-2b49-4d70-9e31-6a5f8c2d1047,PU,Animal Crossings,59.99
2a7d9e43-8c51-46b0-b3f2-5d1e7a9c6048,PU,Oculus Rift,199.99
d8b4f261-3a95-4e70-8c12-6f5d9a2b7043,PU,Vive,599.99
4c9e2a71-6d83-45b0-a1f7-3e8c5d9b2046,SV,Console Repair,59.99
9f5b3d82-1c64-47a0-b2e8-6d4f9a1c7053,SV,VR Party Rental,120.00
1b6e8c34-5d92-4f70-a3c1-8e7b5d2f9046,SV,Game Addiction Counseling,1.99
7d2a5f91-3c84-46b0-9e17-5a8d2c6f7043,SB,X-Box Live,50.00
e4c8b271-9a53-4d60-bf12-6e3a7c5d9048,SB,Nintendo Power magazine,120.00
b7e3a912-6c45-4d80-a1f9-2e5b8c7d3046,SB,Disney Plus,89.99
```

# Requirements

You are required to design Java classes to model the problem above and
hold the appropriate data. The classes you design and implement, their
names, and how they relate to each other are design decisions that you
must make. However, you should follow good object oriented programming
principles. In particular, you should make sure that your classes are
designed following best practices.

In addition, your program will load data from the CSV files, construct
(and relate) instances of your objects, and serialize the data into
output files. It is your choice which format you produce, XML or
JSON (or both for extra credit).

For XML, your output file names should be `Persons.xml`,
`Companies.xml` and `Items.xml`; for JSON, your output files
should be `Persons.json`, `Companies.json` and
`Items.json` respectively. Your output files should be placed in
the same `data` directory as the input files.

There is no need to define a rigorous schema in either case. However,
your XML/JSON should be well-formatted and valid. You should follow the general
structures in the examples provided, though some flexibility is allowed
for tag and element names. However, the output should *conceptually*
match the expected output. It must also pass any and all validation
tests (using the validators listed below). In addition, you may (in fact
are *encouraged* to) use a library to serialize your Java classes to XML
or JSON. Some common libraries and more information on each
of the formats can be found with the following resources:

-   XStream, a light-weight XML binding framework (recommended for XML):
    <http://x-stream.github.io/>  

    - Download: <http://x-stream.github.io/download.html> (you'll likely
      want the "XStream Core only" JAR and the "XmlPull" JAR files)
    - Tutorial: <http://x-stream.github.io/tutorial.html>

-   Google-gson (recommended for JSON) library to convert between Java
    objects and JSON: <http://code.google.com/p/google-gson/>  

    - Download: <https://mvnrepository.com/artifact/com.google.code.gson/gson>
    (click the latest version, then in "files", download the JAR file)
    - Tutorial: <https://howtodoinjava.com/gson/pretty-print-json-output/>

-   An XML Validator: <http://www.w3schools.com/xml/xml_validator.asp>

-   A JSON Validator: <http://jsonformatter.curiousconcept.com/>

# Process

For this initial phase, your objects may be simple data containers since
the only thing you are doing with them is parsing data files, creating
object instances, and exporting them in a different format. However,
much of the code you write in this phase will be useful in subsequent
phases, so ensure that you have well-designed, robust, bug-free and
reusable code.

## Testing

You are expected to thoroughly test and debug your implementation using
your own test case(s). To ensure that you do, you are required to design
and include at least one non-trivial test case to demonstrate your
program was tested locally to some degree. Ultimately your application
will be tested on multiple test cases through the grader including those
handed in by your peers.

Understand that the grader is *not* a sufficient testing tool.
grader is a *black-box* tester: you don't have access to its
internals, nor to the test cases, nor can you debug with respect to it.

Also understand what a test case is: it is an input-output that is known
to be good using a method independent of your program (calculated or
verified by hand). We will use your test case when grading other
assignments, so you are encouraged to be adversarial: design test cases
to probe and break "bad" code, but stay within the requirements
specified above.

There are many tools available that will help you generate test data.
Some examples:

-   Mockaroo: <http://www.mockaroo.com>

-   Generate Data: <http://www.generatedata.com>

-   Online Converter: <https://www.convertcsv.com>

# Artifacts -- What you need to hand in

-   Your program *must* be runnable from a class named
    `DataConverter.java` which *must* be in the package
    `com.bgi`; you should organize all other classes into
    other packages.

-   Your input/output test case files *must* be in a `data`
    directory in your project when you hand it in.

-   You must follow the instructions for how to build your project as a
    single JAR file in Appendix B of the Project Description document.
    Name your JAR file `Project.jar`

-   In addition, you will be writing a design document. The first draft
    of this document is due 1 week prior to this assignment.

## Common Errors

Some common errors that students have made on this and similar
assignments in the past that you should avoid:

-   Design should come first--be sure to have thought out a design for
    your objects and how they relate and interact with each other before
    coding.

-   OOP requires more of a bottom-up approach: your objects are your
    building blocks that you combine to create a program. This is in
    contrast with a procedural style which is top-down.

-   Worry about the design of objects before you worry about how they
    are created.

-   A good litmus test: if you delete your driver class, are your other
    objects still usable? Is it possible to port them over to some other
    uses or another application and have them still work without
    knowledge of your driver program? If yes, then it is probably a good
    design; if no, then you may need to reconsider what you're doing.

-   Objects should be created via a constructor (or some other pattern);
    an object should not be responsible for parsing data files or
    connecting to a database to build itself (a Factory pattern is much
    more appropriate for this kind of functionality).

-   Encapsulation should be respected. Appropriate data fields and
    appropriate types should be defined for each class. Visibility
    should be restricted with access done through accessor/mutator
    methods. Any methods or functionality that acts on a class's data
    should be encapsulated in the class (unless usage of an external
    library makes it inappropriate). If a value is based on an object's
    state and that state is mutable, then the value should be recomputed
    based on the state it was in at the time that the value was asked
    for.

-   Classes should be designed as stand-alone, reusable objects. Design
    them so that they could be used if the application was changed to
    read from a database (rather than a file) or used in a larger
    Graphical User Interface program, or some other completely different
    framework.

# Rubric (100 Points Total)

Grading will be based on the following criteria.

## Style (5 Points)

- Clean, well-organized, and readable code
- Meaningful identifier names
- Proper use of whitespace
- Consistent coding style
- No debugging or dead code remains

## Documentation (5 Points)

- Class- and method-level documentation for all non-trivial methods
- Complex blocks of code are commented
- No unnecessary or development-style comments remain
- Code is otherwise self-documenting

## Design (25 Points)

- Classes are implemented and utilized properly
- Classes are well-designed:
  - State and interface make sense
  - Encapsulation is respected
  - Each member field has an appropriate type
  - Each class properly models the entity it represents
  - Constructors are appropriately defined and used
  - Accessor (and, where appropriate, mutator) methods are properly implemented
- Good adherence to SOLID principles:
  - **-5 to -10 points** if the `DataConverter` class violates the Single Responsibility Principle and becomes a "god class"
  - **-5 points** for bad modeling (not defining a class when appropriate)
  - **-5 points** for bad modeling (not using a class when appropriate)
  - **-5 to -15 points** for breaking encapsulation, depending on severity
- Points will not be deducted for the following, but keep these recommendations in mind:
  - Inheritance is not necessary for this phase, but it will be for the next; avoid designing yourself into a corner
  - Prefer dynamic data structures, such as `List`s or `Map`s, instead of arrays
  - Prefer immutable objects in general; avoid setters

## Correctness (50 Points)

- The submitted JAR must contain the required code and artifacts and run properly on the grader
- All test cases must execute correctly and display the expected output
- Output must be valid and well-formatted

## Test Case(s) (15 Points)

- A valid, non-trivial test case has been submitted with the correct file names, is well-formatted, and executes correctly

## Bonus/Honors Items (10 Points Each)

- Both XML and JSON formats are used
- Test case submitted one week prior to the due date:
  - To receive this bonus, all test case files (CSV and XML or JSON) must be submitted through WebHandin inside your JAR file, as specified in the Project Overview.
  - All files must be well-formatted and **must not be copies of ours**
