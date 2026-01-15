JAVA NOTES (Formatted and Corrected)

---------------------------------------------------------
ARRAY
---------------------------------------------------------
➡️ Definition:
An array is a collection of similar types of data stored in consecutive memory locations.
In Java, arrays are objects; hence, they are created on heap memory.

---------------------------------------------------------
Steps to Create an Array:
---------------------------------------------------------
Step 1: Declare an array type with its reference.
    int[] arr;

Step 2: Create an object and assign it to the reference.
    int[] arr = new int[5];

Step 3: Assign values to array elements.
    arr[0] = 10;
    arr[1] = 11;

👉 Arrays start with index 0.

Step 4: The size of the array, once declared, is fixed.

⚠️ If we try to access a memory location that doesn’t exist, an exception is thrown.
Exception Name: ArrayIndexOutOfBoundsException

---------------------------------------------------------
Way 2:
---------------------------------------------------------
    float[] marks = new float[2];
    marks[0] = 88.9f;
    marks[1] = 99.1f;

---------------------------------------------------------
Way 3:
---------------------------------------------------------
    String[] subjects = {"Java", "Spring"};

    int[] arr = {1,2,3,4,5,6,7,8,9,10};

    for(int i = 0; i < 10; i++) { // Basic for loop
        System.out.print(arr[i]);
    }

---------------------------------------------------------
ENHANCED FOR LOOP (For-each loop)
---------------------------------------------------------
➡️ When we want to iterate over arrays or collections sequentially from beginning to end, we use an enhanced for loop.
➡️ Added in JDK 1.5.

Syntax:
    for(data_type variable : array_name) { }

Example:
    for(String s : subjects) {
        System.out.println(s);
    }

---------------------------------------------------------
Passing Values to args[] Array:
---------------------------------------------------------
If we don’t pass values to args[], an exception occurs.

To pass values:
➡️ Right click → Run as → Configuration → Arguments tab → Program arguments → Pass values → Apply → Run.

---------------------------------------------------------
FINAL Keyword
---------------------------------------------------------
Usage:
1️⃣ If used with a variable → value cannot change (declares a constant).
2️⃣ If used with a method → method cannot be overridden.
3️⃣ If used with a class → class cannot be inherited.
Example -> Math.PI
---------------------------------------------------------
Naming Convention for Constants:
---------------------------------------------------------
1️⃣ All letters should be uppercase.
   Example: final int NUMBER = 10;

2️⃣ If it consists of multiple words, separate each with an underscore.
   Example: final int MAX_HEIGHT = 6;

3️⃣ final Method → Cannot Be Overridden

A final method cannot be overridden in a subclass.

classes like -> String are final, 
java.lang.Object class, the finalize() Method
---------------------------------------------------------
ENUM
---------------------------------------------------------
1️⃣ When we want a user to pick a value from a predefined list, we use ENUM.
2️⃣ ENUM was added in JDK 1.5.
An enum is a special class in Java that represents a fixed set of constants.
Example:
    public enum GenderType {
        MALE,
        FEMALE
    }

Usage:
    GenderType g = GenderType.MALE;
    System.out.println(g);

✅ Enum constants are by default static and final.

🔍 Internal Java Behavior

Behind the scenes, the compiler treats your enum like this:

enum Day {
    MONDAY, TUESDAY, WEDNESDAY;
}


is roughly equivalent to:

class Day {
    public static final Day MONDAY = new Day("MONDAY", 0);
    public static final Day TUESDAY = new Day("TUESDAY", 1);
    public static final Day WEDNESDAY = new Day("WEDNESDAY", 2);
}


✅ So, each constant is:

static → belongs to the class
final → can’t be reassigned

Built-in Enum Example:
    RetentionPolicy.SOURCE

Naming Convention for ENUM:
1️⃣ First letter of each word should be uppercase.
2️⃣ Enum name should be a noun, suffixed with “Type”.
   Example: GenderType, MessageType

---------------------------------------------------------
SETTER
---------------------------------------------------------
➡️ Used to change the value of a specific attribute.

Naming Conventions for SETTER:
1️⃣ Method should be public.
2️⃣ Return type should be void.
3️⃣ Method name should start with “set” followed by the attribute name (first letter capitalized).
4️⃣ Method should accept one argument of the same type as the attribute.

Example:
    public void setMarks(float marks) {
        this.marks = marks;
    }

---------------------------------------------------------
GETTER
---------------------------------------------------------
➡️ Used to get the value of a specific attribute.

Naming Conventions for GETTER:
1️⃣ Should be public.
2️⃣ Return type should match attribute type.
3️⃣ Method name should start with “get” followed by the attribute name (first letter capitalized).
4️⃣ Should not accept arguments.
5️⃣ Should return the value of the attribute.

Example:
    public float getMarks() {
        return this.marks;
    }

📌 It is a convention to write getter and setter methods for each private attribute in a class.
📌 Widely used by frameworks like Spring and Hibernate.

---------------------------------------------------------
CLASS STRUCTURE
---------------------------------------------------------
class Student {
    // Attributes
    // Constructors
    // Setters and Getters
    // Methods
}

---------------------------------------------------------
INHERITANCE
---------------------------------------------------------
Diagram:
            "is-a"        "is-a"
Rectangle <--------- Shape ---------> Circle

1️⃣ Inheritance is a major pillar of OOPs.
2️⃣ It implements the “is-a” relationship.
3️⃣ Implemented using the “extends” keyword.
4️⃣ Allows creation of a new class by inheriting properties of an existing one.

Existing class → Super class / Base class / Parent class  
New class → Sub class / Derived class / Child class

---------------------------------------------------------
Benefits of Inheritance:
---------------------------------------------------------
1️⃣ Code reusability – no need to rewrite common code.
2️⃣ Enables Polymorphism.

---------------------------------------------------------
Behavior of Constructors:
---------------------------------------------------------
➡️ When an object of a subclass is created, constructors execute from top to bottom (hierarchy order).
➡️ Constructor execution includes an implicit call to `super()`.

If no argument constructor is missing in the superclass, a compilation error occurs.

---------------------------------------------------------
Hierarchy Example:
---------------------------------------------------------
Object → Shape → Circle

Every class in Java directly or indirectly extends the Object class.

---------------------------------------------------------
Method Overriding
---------------------------------------------------------
➡️ Used when we want to change the implementation of a base class method in the child class.

Rules for Overriding:
1️⃣ Method name must be the same.
2️⃣ Method signature must be the same.
3️⃣ Access specifier cannot be more restrictive.
4️⃣ Cannot add broader checked exceptions.

✅ Provides **Dynamic Polymorphism** (Run-time polymorphism).

➡️ In Java, method selection happens at runtime based on the type of the object created.

Annotation Example:
    @Override // Checks if overriding is correct (recommended)

---------------------------------------------------------
FINAL CLASS EXAMPLES:
---------------------------------------------------------
1️⃣ String
2️⃣ System

---------------------------------------------------------
toString() Method
---------------------------------------------------------
1️⃣ Each class should override toString() to return meaningful information.
2️⃣ Present in Object superclass.

Example:
    @Override
    public String toString() {
        return this.rollNumber + " " + this.name + " " + this.marks;
    }

---------------------------------------------------------
NOTE:
---------------------------------------------------------
If a parent class is declared as final, it cannot be inherited.

---------------------------------------------------------
END OF NOTES
---------------------------------------------------------
