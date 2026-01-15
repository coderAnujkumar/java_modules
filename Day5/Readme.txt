Has-a relationship:
When we declare reference of one type as member or attribute of other class, it is has-a relationship.
Ex: Scanner — System.in,
System.out
“A has a B.” Example: a Student has an Address, a Car has an Engine.


Types of has-a relationship:
can be categorized into following two types:
1.Containment is also known as Composition.
2.Aggregation
Composition: When two objects are tightly associated with each other, that is when we delete container object (Student), contained (Address) object should also not exist. This relationship also known as Composition.
CODE Example
public class Student {
    private Address address; // composition - Student creates/manages Address
    public Student(String street) {
        this.address = new Address(street); // Student controls Address creation
    }
    // no setter exposing address reference
}
class Address {
    private String street;
    Address(String street){ this.street = street; }
}
When to use: 
When one object is logically part-of another and does not make sense separately.
Aggregation: When two objects are loosely associated with each other, that is when we delete container object (Student), contained object should not be deleted. This relationship also known as Aggregation.
Examples: Student associated with Teacher,
public class Student {
    private Teacher advisor; // aggregation - reference to an externally managed object
    public Student(Teacher advisor){
        this.advisor = advisor;
    }
    public Teacher getAdvisor(){ return advisor; } // exposes reference
}
class Teacher {
    private String name;
    Teacher(String name){ this.name = name; }
}
When to use: 
When objects are related but independent, or when you want sharing (many-to-one or many-to-many).


Static Import:

This feature is added in JDK 1.5(java 5);

It is used to import static method, static variable outside the class.

This should be used only if one specific static member is being frequently used in a class.
Unnecessary static import can reduce the readability of the application.

Syntax:
import static fully_qualified_class_name.the_static_member_name
import static fully.qualified.ClassName.staticMember;       // single member
import static fully.qualified.ClassName.*;                  // all static members

Use case of this is:
JUnit method:
Example (useful with JUnit / Math)
Before:
double r = Math.sqrt(4);
int max = Math.max(a, b);
With static import:
import static java.lang.Math.*;
// ...
double r = sqrt(4);
int max = max(a, b);
Note:
Best practice: prefer explicit class name for rarely used static members; 
use static import selectively.

Array of references:

Student[] students = new Student[2];
There are no Student objects in memory yet… unko banane padhenge.
When we create (declare) array of class type, we actually create array of references of that type and not the actual object.
Important point: This creates an array of references, not the objects themselves. Initially, each array element is null.

students[0] = new Student("Alice");
students[1] = new Student("Bob");

Alternatively:
Student[] students = { new Student("Alice"), new Student("Bob") };
Why this matters

1->NullPointerException risk if you try to use slots before initializing:
students[0].getName(); // NPE if students[0] == null


2->You can share references:
Student s = new Student("X");
students[0] = s;
students[1] = s; // both slots refer to same object


3-> You can also store subclasses (polymorphism):
Person[] arr = new Person[2];
arr[0] = new Student(...);
arr[1] = new Teacher(...);




Inner Class:
A class which is defined inside other class is known as inner class.
There are following types of inner classes:

1. Regular Inner Class (non-static member inner class)
When the class is defined inside other class but outside method, without static modifier, it is known as Regular Inner Class.
Regular inner class can access all the fields and methods of outer class directly.
Regular inner class declares its own fields and methods.

Example:
public class DemoRegularInnerClass { //OuterClass
    // regular inner class
    class Inner {}
}
public class Outer {
    private int x = 10;
    class Inner {
        void show() {
            System.out.println("x = " + x); // direct access to outer's private field
        }
    }
}

2. Method Local Inner Class:

If a class is defined inside an outer class method, it is known as method local inner class.
Key properties:
Scope limited to method. Cannot have access modifiers like public or private.
Prior to Java 8, it could only access final local variables. Since Java 8, it can access effectively final variables (variables not modified after initialization).
Useful for temporary small helper implementations used only inside the method.
Example:

public class DemoRegularInnerClass { //OuterClass

    void display() {
        // Method local inner class
        class MethodLocal {}
    }
}
EX:
public class Outer {
    void doSomething() {
        final int id = 5; // effectively final allowed
        class MethodLocal {
            void printId() {
                System.out.println("id = " + id);
            }
        }
        MethodLocal ml = new MethodLocal();
        ml.printId();
    }
}


3. Static Inner Class:

When the class is defined inside other class but outside method, with static modifier, it is known as Static Inner Class.
Static inner class can access only static fields and methods of outer class directly.
Static inner class declares its own fields and methods.

Example:

public class DemoRegularInnerClass { //OuterClass
    // Static Inner Class
    static class StaticInner {}
}

Use case:

These are used to create classes with high cohesion and hiding internal details.
Example: Java collection classes use internally inner classes (ArrayList).

Inner class .class file naming

Regular Inner Class:
DemoRegularInnerClass$Inner.class

Method Local Inner Class:
DemoRegularInnerClass$1MethodLocal.class

Static Inner Class:
DemoRegularInnerClass$StaticInner.class

Access rules and visibility (summary):

1.Regular inner: can access outer's instance and static members (including private).
2.tatic inner: can access only outer's static members directly.
3.Method-local and anonymous: can access effectively final local variables from their enclosing method (since Java 8).
4.From outside: instantiation differs:
4.1 Regular: outer.new Inner()
4.2 Static: Outer.StaticInner si = new Outer.StaticInner()
4.3 Method-local: only available inside the method

Interface:

It is used to create loosely coupled application.
It is used to define the contract.
Used for implementing multiple inheritance.

Syntax for Declaring Interface:
interface Name {

}

Naming Convention for Interface

First letter of each word should be in upper case.

Interface name should end with able.
Example: Printable, Runnable, Callable, Serializable...

By default every interface is abstract.
Writing the abstract keyword is optional.
It is not recommended to write abstract keyword.

Object of interface cannot be created.

You cannot create an object of an interface because 
it contains abstract methods with no body.
Example:
Drawable d = new Drawable(); ❌ not allowed

But reference of interface can be created:
Drawable d; ✔ allowed

Till JDK 7, methods in an interface are by default abstract.
Writing abstract keyword is optional.
By default each method in an interface is abstract and public.

Interfaces can contain variables which are by default public static final.
int x = 10;   // becomes public static final int x = 10;

A class can implement one or more interfaces.
If a class is implemented with interface, it must override all the methods of the interface.
A class implementing an interface must override all abstract methods
And interface can extend another interface.

Combination:
1.class extends class:
class Parent {
    void greet() {
        System.out.println("Hello from Parent");
    }
}
class Child extends Parent {
}
2.class implements interface:
A class can implement multiple interfaces:
class MyClass implements A, B, C { }
This is how Java achieves multiple inheritance behavior.
EX:
interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying");
    }
}
3.interface extends interface

Default Methods (JDK 8 Feature)
->Implemented method in interface is known as default method.
->Before Java 8 → interfaces had only abstract methods.
->From Java 8 → interfaces can have default methods.
Example:
default void printlnFormat() {}

default void show() {
    System.out.println("Default implementation");
}

It is not mandatory for a class to override default methods.
In interface we can define static methods also.
EX:
You can write static methods inside an interface:
interface A {
    static void test() {
        System.out.println("Inside static method");
    }
}
Call them like:
A.test();

JDK 8 Feature (Interface Reference)
There is a special relation between reference of an interface and object of a class implementing that interface which allows reference of an interface to refer to object of implemented class.

Example:
T1 m = new MyClass();

Marker Interface:
Interface having no methods declared is known as marker interface.
It is also known as tagging interface.

A marker interface has no methods.

Examples:
Serializable
Cloneable
RandomAccess

They are used by:
JVM
Frameworks
Libraries

Purpose:
They provide metadata.
Example: Serializable.
These interfaces are used as metadata providers,

which can be used by JVM / Framework to perform some operation on classes implementing these interfaces.

It is used to save the object state in file system.

Type of Interface
Functional Interface:

An interface containing exactly one abstract method is known as Functional Interface.
This term was introduced in JDK 8.

Such interface is used to declare Lambda Expression.
Lambda expression introduced in JDK 8.
Lambda expression is an anonymous function that implements a functional interface.
To create lambda expression we need functional interface.

To annotate any functional interface use:
@FunctionalInterface
Example:
int a = 10;
Printable f = () -> {};


Lambda expression function signature must match with signature of functional interface method which is used to create lambda expression.

Rules for Lambda Expression

Example base:
Taxable c = (double income) -> { return income * 38.9; };

1. Writing data type of argument is optional

Taxable c = (income) -> { return income * 38.9; };

2. If only one argument, writing () is optional

Taxable c = income -> { return income * 38.9; };

3. If only one statement in lambda body, writing {} is optional

Taxable c = income -> return income * 38.9;

4. If lambda contains only one statement and we don't write {} and the statement is return statement, then writing return keyword is NOT allowed

Taxable c = income -> income * 38.9;

Practice on lambda funtion:
1️⃣ Write a lambda to print “Hello Lambda”
@FunctionalInterface
interface Printable {
    void print();
}
Lambda function:
Printable p=()->System.out.println("Hello Lambda");
p.print;

2️⃣ Lambda with one parameter
@FunctionalInterface
interface Showable {
    void show(String msg);
}

Showable s=(strring s)->{syso("Message"+msg);}
3️⃣ Lambda with two parameters
@FunctionalInterface
interface Addable {
    int add(int a, int b);
}
Lambda function
Addable a=(a,b)->{return a+b};
Addable a=(a,b)-> a+b;

4️⃣ Lambda that returns square of a number
@FunctionalInterface
interface Calc {
    int square(int n);
}
Lambda function:
Calc c= n-> n*n;
5️⃣ Lambda that returns true if number is even
@FunctionalInterface
interface EvenCheck {
    boolean isEven(int n);
}
Lambda function:
EvenCheck num=n-> n%2==0;