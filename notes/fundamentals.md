# Fundamentals

A function is a block of code that performs a task. These should always have a descriptive name that clearly identifies the purpose of the function. Functions should always belong to a class. 

A class is a container for related functions. A method is a function that is a part of a class. An object is an instance of a class. 

Access modifiers are used to set the access level for classes, attributes, methods, and constructors e.g. Public, Private. 

Classes are named using the PascalNamingConvention, methods are named using camelNamingConventions

## Types

Primitive types store simple values, while Reference types store complex objects

### Primitive

You do not need to allocate memory for these types, it is automatically released by the Java Runtime Environment

- Byte [ -128, 127 ]
- Short [ -32K, 32K ]
- Int - [ -2B, 2B ]
- Long - very large numbers
- Float - decimal numbers
- Double - larger decimal numbers
- Char - A, B, C, ...
- Boolean - True/False

### Reference 

Memory must be allocated to reference types using the new operator. 

### Casting

Implicit casting is where the compiler automatically converts data from one type to another without needed to be instructed. This happens when the target type can safely represent the source value without loss of precision or data. 

Explicit casting is converting a value from one data type to another through explicit instruction within the code. 

This type of casting is used in most frameworks as input from a user almost always takes values as a String. 

## Types of Errors

### Syntax (Compile-time)

These errors prevent us from compiling our programs. This is when the grammar (or syntax) of Java is not followed. 

Some common errors could be:

- specifying a variable without a type
- Forgetting a semicolon at the end of a statement
- Mispelling or incorrectly capitalising a variable
- Using reserved keywords as variable names
- Using single equals signs to compare values

### Run-time

A debugger is usually used for these types of errors due to them being harder to spot. 

## Packages

Code must be packaged into a jar file which contains all of your code for distribution to be deployed. 

An artefact is an assembly/combination of all project assets. 








