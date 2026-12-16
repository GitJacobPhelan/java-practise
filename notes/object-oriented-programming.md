# Object-Oriented Programming

## Classes

Classes are a blueprint for creating objects.

Objects are an instance of a class. 

The var keyword allows the compiler to detect the type of the variable name when instantiating a class based on what is on the right side of the assigment operator. This is good for shorter and cleaner code. 

## Memory Allocation

The heap stores objects.

The stack stores primitives and short-lived variables.

Garbage collection automatically removes unused objects on the heap

## Coupling

Coupling is the level of dependency between classes. 

There is no such thing as zero coupling, but we should aim to reduce it where possible. 

The more classes are coupled to each-other, the more costly changes to them are going to be. 

Coupling can be reduced by declaring classes as private that aren't necessary for the main method. 

## Method Overloading 

This is where multiple methods can have the same name with different parameters. E.g. one with parameters and another without in case the parameter may be set as 0 (Such as extra hours to calculate wages).

As a rule of thumb, a method should only really be overloaded 3-5 times because overloading multiple times causes code to look ugly, be hard to maintain, and difficult to navigate.

It is generally better to overload methods when dealing with different types of parameters. E.g. one may take an integer, the other may take a string. It's a concept to be aware of but shouldn't be overused. 

## Constructor Overloading

Constructors can also be overloading (they are technically methods). An example of this could be that some employees wages can take into account extra hours they may do, whereas some employees may not do extra hours at all. It is possible, and sometimes preferred, to just set the extra hours to 0, but another way of doing this is to overload the constructor which takes the values. 

## Static Members

In OOP, a class can have two types of members, instance members or static members. Instance members belong to instances or objects. In contrast, we have static members. These are fields and methods that belong to a class. 

These static members are used in situations where you want to represent a concept that should be in a single place. E.g. number of employees as that concept does not belong to each individual employee 

Therefore, they are used when a value is independent of objects, and we want to share it across all objects. 

Methods can also be static. 

The main method is declared as static to enable Java Runtime to directly call this method without having to create an object.

## Key questions and answers

1. What is the difference between a class and an object?

A class is a blueprint or template for
creating objects. An object is an
instance of a class.

2. What does instantiating mean?

Instantiating means creating an instance of a class: new Customer()

3. What is the difference between stack and heap memory? How are they managed?

Stack is used for storing primitive types (numbers, boolean and character) and variables that store references to objects in the heap. Variables stored in the stack are immediately cleared when they go out
of scope (e.g. when a method finishes execution). Objects stored in the
heap get removed later on when they’re no longer references. This is
done by Java’s garbage collector.

4. What are the problems of procedural code? How does object-oriented programming help solve these problems

Big classes with several unrelated methods focusing on different concerns and responsibilities. These methods often have several parameters. You often see the same group of parameters repeated across these methods. All you see is procedures calling each other passing arguments around.

By applying object-oriented programming techniques, we extract these
repetitive parameters and declare them as fields in our classes. Our
classes will then encapsulate both the data and the operations on the
data (methods). As a result, our methods will have fewer parameters
and our code will be cleaner and more reusable.

5. What is encapsulation?

Encapsulation is the first principle of object-oriented programming.
It suggests that we should bundle the data and operations on the data
inside a single unit (class).

6. Why should we declare fields as private?

How we store data in an object is considered an implementation
detail. We may change how we store the data internally. Plus, we don’t
want our objects to go into a bad state (hold bad data). That’s why we
should declare fields as private and provide getters and or setters only if
required. These setters can ensure our objects don’t go into a bad state
by validating the values that are passed to them.

7. What is abstraction?

Abstraction is the second principle of object-oriented programming.
It suggests that we should reduce complexity by hiding the unnecessary
implementation details. As a metaphor, think of the remote control of
your TV. All the complexity inside the remote control is hidden from
you. It’s abstracted away. You just work with a simple interface to
control your TV. We want our objects to be like our remote controls.

8. What is coupling?

Coupling represents the level of dependency between software
entities (e.g. classes). The more our classes are dependent on each other,
the harder it is to change them. Changing one class may result in several
cascading and breaking changes.

9. How does the abstraction principle help reduce coupling?

By hiding the implementation details, we prevent other classes from
getting affected when we change these details. For example, if the logic
board and transistors inside a remote control change from one model to
another, we’re not affected. We still use the same interface to work with
our TV. Also, reducing these details and exposing fewer methods makes
our classes easier to use. For example, remote controls with fewer
buttons are easier to use.

10. What are constructors?

Constructors are called when we instantiate our class. We use them
to initialise our objects. Initialisation means putting an object into an
early or initial state (e.g. giving it initial values).

11. What is method overloading?

Method overloading means declaring a method with the same name
but with different signatures. The number, type and order of its
parameters will be different.

12. What are static methods?

Static methods are accessible via classes, not objects.