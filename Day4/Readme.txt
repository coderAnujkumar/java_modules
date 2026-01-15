String:-
Ex
        String city=new String("Mumbai");
		System.out.println(city); // invoke toString() of String class.
		String s=new String();
        System.out.println(city.length());
		System.out.println(city.equals("Delhi"));
		System.out.println(city.charAt(0));
		System.out.println(city.substring(2));
		System.out.println(city.substring(2,4));
        String newCity=city.replace('M', 'P')
        System.out.println(city);
        System.out.println(newCity);

1. This is frequntly use class;
2. It is present in java.lang package.
3. String is immutable once the object is created its containts can not be change 
any attempt to change the containts will create new String object 
and Existing object would remain unchange.
4. String object can be created with as well as without new keywords.
EX:-   String s3="a";
       String s4="B";
5.String object with " " are stored on String constant pool which is a special area reserved only for string object 

thats why java choose to make String to be immutable because we cache in String pool 


Question1:-In Which case String are not good idea?
If Frequent changes and updation is the requirement than String is not the right choise.


than we use String Buffer.

String Buffer.
        StringBuffer sb=new StringBuffer("abcd");
		System.out.println(sb.length());
		sb.insert(2, "jkl");
		System.out.println(sb);


It is a class it is present in java.lang
2.String Buffer is Mutable.
3. String buffer is a thread safe class.
4. hence it is slowing performance.


String is a Final class,


String Builder:
1. it is a class it is present in lang;
2. String Buffer is  a mutable.
3.it is not thread safe. better in performance as compare to String Buffer.
4. String builder was added in jdk5.


Inharitance:
there is a special relationship between refrance of the supper class and 
object of subclass that allows refrance of super class to refrance to object of any of it sub class.
    Ex Shape s= new Circle(2,"red");
🔹 Step 1: Understanding Classes and Inheritance

Let’s say you have two classes:

class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle");
    }
    void area() {
        System.out.println("Area = πr²");
    }
}
Here:

Shape → superclass / parent class
Circle → subclass / child class
🔹 Step 2: Object Creation in Normal Way
Normally, you would create an object like:
Circle c = new Circle();
c.draw();
c.area();


This means:

Reference type = Circle

Object type = Circle

✅ You can access everything inside Circle (and Shape).

🔹 Step 3: Superclass Reference, Subclass Object
Now look at:
Shape s = new Circle();
This means:
Reference type → Shape (parent)
Object type → Circle (child)
This is allowed in Java because of inheritance and polymorphism.

🔹 Step 4: Why this is allowed?
Because every Circle is a kind of Shape.
This is called an “is-a relationship.”
✅ So, a Shape reference can point to any object that is-a Shape,
like Circle, Rectangle, Triangle, etc.

🔹 Step 5: What you can access?
When you do:
Shape s = new Circle();
s.draw();


➡️ The method from Circle will run, even though the reference is of Shape.
This is called Runtime Polymorphism (Dynamic Method Dispatch).

Because at runtime, the JVM checks which object is actually created (Circle) and executes that version of the method.

Example Output:
Shape s = new Circle();
s.draw();


✅ Output:
Drawing a circle
🔹 Step 6: What you cannot access?
Since the reference type is Shape,
you can only access methods defined in Shape class, even though the object is of Circle.
Example:

s.area();  // ❌ Error! area() is not in Shape class


To access it, you must type cast:

((Circle) s).area(); // ✅ Works fine

🔹 Step 7: Real-life Analogy

Imagine:

Shape is like a blueprint of all shapes

Circle, Square, Triangle are specific types

You can say:

“This is a shape.” ✅ (general reference)

But you cannot say:

“This shape has a radius” ❌
Unless you know it’s a Circle.


Abstract:

Method which are declare but not define are abstract method; no Code Body 
public  float calculateArea(){};
Syntax 
1.Methods end With A Semicolon ; with out {} curlybraces and abstract Modifier use with a method.
EX   public abstract float calculateArea();
2. In java Abstract Method can be declare only inside abstract Class 
public abstract class Shape {
	public  abstract float calculateArea();
}
🧠 Concept: What is an Abstract Method?

Abstract Method = a method that is declared but not defined (no body, only the signature).

Example 👇

public abstract float calculateArea();


abstract → keyword tells Java that this method doesn’t have a body.

No { } — it ends with a semicolon (;).

It’s meant to be overridden by subclasses later.

🧩 Why do we use Abstract Methods?

👉 Because sometimes we know what a method should do (its purpose),
but we don’t yet know how it will be done — the details depend on the subclass.

Example:

Every Shape has an area, but

A Circle calculates it differently (πr²)

A Rectangle calculates it differently (l × b)

So we say:

abstract class Shape {
    public abstract float calculateArea();
}


Now every subclass must define its own version of calculateArea().

🧩 What is an Abstract Class?

Abstract class = a class that cannot be directly instantiated (no object can be created) but can be inherited (extended).

🔹 Rules and Properties of Abstract Class
Rule	Explanation	Example
1️⃣	Must be declared with abstract keyword	public abstract class Shape {}
2️⃣	Can have abstract and non-abstract methods	Can mix both types
3️⃣	Can have variables, constructors, and static members	Yes, just like normal class
4️⃣	Cannot create an object directly	new Shape() ❌ error
5️⃣	Can have constructors — called when subclass object is created	✅ yes
6️⃣	Used to create a base blueprint for child classes	Like Shape → Circle, Rectangle
7️⃣	If subclass doesn’t override all abstract methods → it must also be abstract	
🔹 Example:
// Abstract Class
abstract class Shape {
    String color;

    // Constructor
    Shape(String color) {
        this.color = color;
        System.out.println("Shape constructor called");
    }

    // Abstract Method
    public abstract float calculateArea();

    // Normal Method
    public void displayColor() {
        System.out.println("Color: " + color);
    }
}


Now, subclass:

class Circle extends Shape {
    float radius;

    Circle(float radius, String color) {
        super(color);  // Calls Shape constructor
        this.radius = radius;
    }

    @Override
    public float calculateArea() {
        return 3.14f * radius * radius;
    }
}

🔹 Main Class:
public class TestAbstract {
    public static void main(String[] args) {
        // Shape s = new Shape(); ❌ Error (cannot instantiate abstract class)
        Shape s = new Circle(5, "red"); // ✅ Allowed

        s.displayColor();
        System.out.println("Area = " + s.calculateArea());
    }
}


Output:

Shape constructor called
Color: red
Area = 78.5

🔹 What’s happening here?
Step	Explanation
1️⃣	Shape is an abstract class → acts like a base blueprint
2️⃣	It defines what should exist (calculateArea) but not how
3️⃣	Circle gives the real formula → implements that method
4️⃣	When you create a Circle object, the Shape constructor runs first
5️⃣	You can store that object in a Shape reference (like Shape s = new Circle(...))
🔹 Important Concept:

“The most generic class in the hierarchy is marked abstract.”

That means:

Shape = abstract (generic)

Circle, Rectangle, FilledCircle = concrete (specific)

Hierarchy example:

Shape  →  Circle  →  FilledCircle


Somebody in the chain must implement the abstract methods.

🔹 Concrete Class

A class whose object can be created is called a concrete class.

Circle here is concrete because it provides implementations of all abstract methods.

If it didn’t, it must also be declared abstract.

🔹 Can a class be abstract without abstract methods?

✅ YES!₹

Example:

abstract class Vehicle {
    void start() {
        System.out.println("Starting...");
    }
}


It has no abstract methods.

But we still make it abstract so that no object can be created directly.

Used for logical grouping or security reasons (to prevent direct use).


refrance of abstract class can be created.  EX Shape s

Object of abstract class can not be created;

Which means s=new Shape;    // Cant instantiate abstarct class (ERROR).

Abstract class can contain instance, method,constructor,Static Method ,Static Variables.
Abstract class Cunstructor Executed When object of Its Chilled class is Created.
The Most Genric Class In the hirarcy IS mark as Abstruct Class.
If a Class Is Extending Abstract Class it must override all the Abstruct Method of the abstarct Class otherwise subclass must also be declare As Abstract 
shape-----> circle----->filled Circle   Somebody in the hirarcy override the methods;

Class which object can be created known as Concrete class .NON Abstract Classes are Concrete class.
class can be Abstract Without having Any Abstract Method.



Refrance Variable Casting:

There Are Following Two Type 
1.UpCasting;
Try to assign SubType Refrance to Its Supper Type;  
Ex  Shape s;
Circle c=new Circle;
s=c;
<---

UpCasting is Implicit and Safe

2.DownCasting:
Try to assign SuperType Refrance to  SubType  is Known as DownCasting;
DownCasting Must be done explicitly.
DownCasting can be Risky.

⚠️ Why Downcasting is Risky?

Because the compiler cannot tell at compile time what the object actually is —
it only checks the reference type.

At runtime:
If the object really is a Circle, it works.
If it’s not (e.g., just a Shape), it throws a ClassCastException.

package:
named collection of related classes , Enum, interfaces...
relation can be by purpose, is a relationship , has a relationship
Package is a directory  
Java is set to be package centric language meaning each and every class is defined in package 

Naming convention for Package:--
Each Letter of the Package Name Should be in Small Case.
Package Name Should in the Reversed Order of the domain 

Example aitycp.org
Package name should be org.aitycp.jo project bna rhe hai vo hoga.


Package Name is mapped to Physical Directory Structure.

Steps to create the package.
1. first line in java Code must be 
Package <name of the package>;

A class which needs to be use Outside the Package Must be imported 

EX import org.ycp.library.Book;
By Default Every Java File Has One Import Statement Available that is 
EX-  import.java.lang.*

import java.lang.*;
and understand what it means, why we don’t usually write it, and what it does.

🧠 1. What is java.lang?
java.lang is one of the core packages in Java.
It contains fundamental classes that are essential for every Java program —
for example:

Class	Purpose
String	To handle text data
Math	For mathematical operations
Object	The parent class of all classes
System	For input/output and environment info
Exception, Throwable	For exception handling
Thread	For multithreading
Class	For reflection and metadata

So basically, without java.lang, your Java code can’t do even basic tasks like printing or using strings.

🧩 2. What does import java.lang.*; mean?
It means:

“Import all the classes inside the java.lang package.”

The * (asterisk) means all classes in that package.

So, theoretically, if you write:

java
Copy code
import java.lang.*;
you are saying:

“I want to use all built-in Java classes like String, System, Math, etc.”

To Avoid Naming Conflicts
Different developers may create classes with the same name (like Date),
so Java uses packages to keep them separate.
Example:
Package	Class	Full Name
java.util	Date	java.util.Date
java.sql	Date	java.sql.Date

Full Package name :  org.ycpait.studentmanagementapp.entity;

import org.ycp.library.Dao; 
Dao Stand for data Access
responsible for intraction with data storage .
Each package should Contain classes interfaces which are related to each other.


Wrapper Classes 
For Each Primitive Type Java Offers associated class known as Wrapper class These Classes Are used to Perform Following Conversion 
1.Primitive to Wrapper
2.Wrapper to Primitive
3.Primitive to string
4.String to Primitive
5.Wrapper to String
6.String to Wrapper

All the Wrapper Classes Are present in Lang Package 

Primitive         Wrapper
byte              byte
short             Short 
int               Integer
long              Long
float              Float 
double            Double
char              Character
boolean           Boolean

use classes
when we deal with collection in java collection can only stores object.


Deprecated:- means old one. This API is old one and not recomended to use may be removes from newer Version 
EX INTEGER with horigontal line 

Auto-Boxing: is the proccess of Implicit Conversion from Primitive to Wrapper Type 
int a = 10;
Integer obj = a;   // autoboxing

Internally:
Integer obj = Integer.valueOf(a);

✔ Where it happens?
Collections (ArrayList, HashMap)
Method arguments
Return values

ArrayList<Integer> list = new ArrayList<>();
list.add(5);   // int → Integer (autoboxing)

Auto-UnBoxing: The proccess of Implicit Conversion from Wrapper to its Primitive is known as Auto- Unboxing;
Converting wrapper object → primitive.

Integer obj = 20;
int x = obj;   // unboxing

Internally:
int x = obj.intValue();

🔷 Auto-Unboxing
When Java does unboxing automatically.

Integer a = 10;
Integer b = 20;
int sum = a + b;   // auto-unboxing happens
Because arithmetic needs primitives.

Null Problem
Integer x = null;
int y = x;   // ❌ NullPointerException

Because Java tries:
x.intValue();  // but x is null
So auto-unboxing can cause runtime error.

Garbage Object:- Any Object that has no Live Refrance from stack is Garbage object Such Object are removed by Garbage collecter

Garbage collecter (GC) 
1.daemon thread  (Service thread)
Ex 
Execution og GC is Completly under the control of JVM 
When We GC Execute and for how long it Runs is Completly Controled by JVM

We can not force JVM to Run but we can Request;
It is for sure When Needed GC will run.
 Regins because of Which Object Looses the Refrance 

1.
 Circle c1=new Circle(2,"ahdh");
 c1=new Circle(3,"dajc");
Re assigning the refrance to new object 

2.
Circle c1=new Circle(2,"ahdh");
c1=null;
 assigning Null Value to Refrance

3. Refrance goes out of Scope 
Ex (Execution of method is over);

Finalize Method is Automaticaly Executed Just Before Garbage collecter collectes the Garbage object.
Finalize Method is Present in Object Superb Class Which We Must Oppropriatly override.
@override

Public void Finalize(){

}