_Local Variable:_
1. Variables which are declared inside a method or block are known as local variables.
2. Lifetime or scope of such variables is limited to the block or method in which they are declared.
3. Local variables can be of any type.

public static void main(String[] args) {
    // TODO Auto-generated method stub
    int age;
    for (int i = 0; i < 10; i++) {
        
    }
    System.out.println(i);   // ERROR i is local to for loop
}

4. Local Variable must be initialized before accessing
Example:
public class Demo {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int age;
        System.out.println(age);   // Local Variable must be initialized before accessing
    }
}

JVM memory arch:
stack             heap
|main |
|age  |
|[i=1]|
 _____

Example:
int i;
for (i = 1; i <= 5; i++) {

}
System.out.println(i);   // output 6

5. Any variable argument is also local to that method.
6. When a problem statement is given to you as an object-oriented developer, we must identify important business entities.
7. What is Entity?
Entity is a real-world thing that has a well-defined structure and behavior.
8. To represent those entities in Java, we define classes and create their objects.

-------------------
INSTANCE variable
-------------------

A variable declared inside the class but outside any method or block without a static modifier is known as an INSTANCE VARIABLE.

Cohesion: Degree to which one class has a single focused responsibility.

All Java classes must be highly cohesive classes.

Benefits of highly cohesive classes are:
1. Such classes are reusable.
2. Easy to maintain = maintainable.

OBJECT

1. Create a reference of student type:
   Student s;
2. Create object and assign to reference variable:
   s = new Student();
   Java objects are created using the new keyword.
3. Objects in Java are always created on heap memory.

public static void main(String[] args) {
    Student s;
    // System.out.println(s);   gives error

    s = new Student();   // works fine

    System.out.println(s.);   // when we type s. all details appear

    System.out.println(s.rollNumber);   // works fine because rollNumber is instance variable
}

Default value to instance variables is assigned based on the data type.

This

this is the reference to the current invoking object.
this reference is implicitly passed to each instance method of a class.

Example:
void display() {
    System.out.println(this.rollNumber);
    System.out.println(rollNumber); // this will also work but it is recommended to use 'this' for readability
    System.out.println(this.name);
    System.out.println(this.marks);
}

Access Specifiers

Java offers the following three access specifiers for access level control:
1. Public: Accessible from anywhere.
2. Private: Accessible only within the same class in which it is declared (e.g., rollNumber, marks).
3. Protected: Accessible within the same package by any class and outside the package only to subclasses by inheritance.

Default:
It is accessible only within the same package.

Level of most restricted:
private -> default -> protected -> public

Each object has its own copy of instance variables, and they are created in the heap.

Constructor

1. It is a special method automatically executed when an object is created.
2. It has no return type.
3. It is used to initialize instance variables.
4. It has the same name as the class name.
5. Constructors can be defined with any access specifier.
6. A constructor without any arguments is known as a No-Argument Constructor.
7. A constructor with parameters is known as a Parameterized Constructor.
in-built constructors in Java --String, Scanner, ArrayList
Example:
public Student(int rollNumber, String name, float marks) {
    this.rollNumber = rollNumber;
    this.name = name;
    this.marks = marks;
}

8. A class having both a no-argument constructor and a parameterized constructor is said to have constructor overloading.

We can make a constructor private, but object creation will cause an error in the main class.

Overloading is possible when:
1. The number of arguments is different, or
2. The data type of arguments is different, or
3. The sequence of arguments is different.

Method Overloading:
If we define more than one method in the same class with the same name but different signatures, it is known as method overloading.

Method signature consists of:
1. Number of arguments
2. Data type of arguments
3. Sequence of arguments

Example:
System.out.println() — println is written with and without arguments.
System.out.println();            // No argument
System.out.println("Hello");     // String argument
System.out.println(10);          // int argument
System.out.println(10.5);        // double argument
System.out.println('A');         // char argument
System.out.println(true);        // boolean argument


Static Variable:
Static = One copy shared by all, accessible without creating objects."belongs to the class, not to an object."
We use static to:
1️⃣ Save memory
2️⃣ Access without creating an object
3️⃣ Use in Utility or Helper Methods
4️⃣ Main method must be static:It’s static because the JVM calls it without creating any object of your class.


1. A variable declared inside a class but outside any method or block with the static modifier is known as a static variable.
2. Only one copy of a static variable is created irrespective of the number of objects of a class.
3. We can apply any access modifier to a static variable.
4. Static variables are assigned default values based on the data type.
5. Methods can also be marked using the static modifier.
6. Static variables and methods are independent of objects; hence they can be directly accessed using the class name.

Static Examples:
- System.out → System is a class and out is a variable.
- main is also an example of a static method.

Scanner
import java.util.Scanner;

Scanner sc = new Scanner(System.in);
int userAge = sc.nextInt();
