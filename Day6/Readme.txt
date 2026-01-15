exception handling:

Any abnormality due to which a program terminates abruptly without intimating or
without informing the user of the system is an exception.
If we don’t want the system (application) to crash abruptly, we must handle the exception.
To do so Java offers the following 5 keywords:

1. What is an Exception?
An exception is an unwanted or unexpected event that happens during program execution and disrupts the normal flow of the program.

1. try :

a. try is a block.
b. It is written inside a method.
c. It is used to write doubtful statements (statements which might generate exceptions).
Only try is not valid.

try {
    int result = num1 / num2;
    System.out.println("result is = " + result);
} catch (ArithmeticException e) {
    System.out.println("cannot divide by zero");
    e.printStackTrace(); // this prints complete stack trace on console needed for debugging
}

exception flow:

As soon as an exception is generated in the try block, control is transferred from the try block to the matching catch block.
No statement in the try block is executed after the statement which generated the exception.
When an exception is generated, an object of that type is created by JVM and it is thrown, which we must catch — that’s why the catch block is there.

Exception handling in Java is object oriented, hence Java offers classes for each type of exception.
Example: ArithmeticException, ArrayIndexOutOfBoundsException, NullPointerException

generic catch block:

Java refers to a generic catch block — it handles all types of exceptions.
Instead of writing every exception, use only the Exception class.

catch (Exception e) {
    System.out.println("generic type handles any type of exception");
}


Generic catch must always be written as the last catch block, otherwise the compiler complains.
You must always have specific catch blocks first, then the generic catch block.

3. finally:

a. It is a block.
b. It is written inside a method.
c. Statements which must be executed irrespective of whether an exception was generated or not should be written in the finally block.
Example: closing the resources.
d. finally block always executes.
e. It is used to avoid resource leakage.
Example: Database connection leakage.

4. throw :

throw keyword is used to throw an exception programmatically, useful in case of user-defined exceptions.

Each exception type in Java is a direct or indirect subtype of Exception class.
Every exception class is a subclass of Exception class.

In Java, there are the following two types of exceptions:
1. unchecked exception:

An exception which is a subtype of RuntimeException is known as an unchecked exception.
Example: NullPointerException
Any exception which is a subtype of RuntimeException is known as an unchecked exception.
Such exceptions are not forced to handle or declare by the Java compiler.

Examples:
NullPointerException
ArithmeticException
ArrayIndexOutOfBoundsException

Example:

public class Example1 {
    public static void main(String[] args) {
        int a = 10 / 0;  // This will throw ArithmeticException
        System.out.println("This line will not be executed");
    }
}

2. checked exception:

Any exception which is not a subclass of RuntimeException is known as a checked exception.
Example: IOException, SQLException, ClassNotFoundException and so on.
Such exceptions are forced to handle or declare by the Java compiler.

import java.io.IOException;

public class DemoThrows {
    public static void main(String[] args) {
        // handling the exception
        IOException e = new IOException();
        try {
            throw e;
        } catch (IOException ex) {
        }
    }
}

5. throws :

It is used to declare that a method might throw an exception.

Hence calling method must either handle or declare to be handled.

throws keyword is used to propagate the exception.

import java.io.IOException;

public class DemoThrows {
    public static void main(String[] args) {
        try {
            readfile();
        } catch (IOException e) {
        }
    }

    static void readfile() throws IOException {
        IOException e = new IOException();
        throw e;
    }
}


Why do we use throws?
When a method can throw a checked exception, Java forces you to either:

Handle it using try-catch, OR

Declare it using throws.

This is called exception propagation — the exception is passed (“propagated”) to the calling method.

User Defined Exception :

These are custom exceptions based on custom business logic. A developer needs to create a user-defined exception class.

Steps to create:

Create a class

Extend it from Exception class for checked exception or extend it from RuntimeException for unchecked exception
Naming convention: every class name should end with Exception

Example:

public class StudentNotFoundException extends Exception {

}

File I/O :
⭐ What is File I/O?
I/O stands for Input and Output.
File I/O means reading from a file or writing to a file.
Java provides special classes in the java.io package to handle files.

Storing data in primary memory would be deleted after the execution of application
Almost all real-world applications want to store data permanently
To do so, we have to store data in secondary storage in the form of files. Java allows dealing with files by offering lots of built-in classes which are present in java.io package.

Java offers two different hierarchies:
->Java gives two main abstract classes:<-
InputStream : this is for reading operation
OutputStream : this is for writing operation

Both are present in java.io
These are abstract classes → cannot be directly used.
Java provides their concrete (non-abstract) subclasses.
Example subclasses:
✔ InputStream (for reading)
FileInputStream → read data from file (binary format)
✔ OutputStream (for writing)
FileOutputStream → write data into file (binary format)

InputStream               OutputStream
      ^                        ^
     |  |                     |  |
FileInputStream         FileOutputStream

⭐ Understanding InputStream and OutputStream
📌 InputStream
Represents data flowing INTO the program (read from a file).
Flow:
File  →  Program
📌 OutputStream
Represents data flowing OUT OF the program (write to a file).
Flow:
Program  →  File

Example of abstract class in the real world is — (Incomplete in original)
An abstract class is like a "template" that provides rules but not detailed implementation.
Example in real life:
A "Vehicle" is an abstract idea.
You cannot create a vehicle directly.
You create:
Car,Bike,Truck
They follow the rules of "vehicle" but give specific implementation.
Similarly:
InputStream is abstract → you cannot create its object.
You create:
FileInputStream
BufferedInputStream
ObjectInputStream

Steps for using File I/O:
Step1:-Identify the operation you want to perform; based on the operation choose the appropriate class.
EX:First decide what you want:
Read from a file → use InputStream classes
Write to a file → use OutputStream classes
Examples:
Want to read PDF? use FileInputStream
Want to write data? use FileOutputStream

Step2:-Create an object of that stream; while creating the object, associate a file with this object by passing name of the file in the constructor.
FileInputStream fis = new FileInputStream("data.txt");

Step3:-Invoke either read or write.
EX:
Reading example:
int data = fis.read();
Writing example:
fos.write(65); // writes ASCII 'A'
Step4:-Close the resources.
You must close the file, otherwise:
Memory will leak
File may get corrupted
Other applications may not access it
Example:
fis.close();
fos.close();

1.When we are trying to read a file using InputStream, Java expects that file must be in existence otherwise FileNotFoundException is thrown.
2.When we are trying to write into the file using FileOutputStream and if the file is not existing, a blank new file would be created.
3.When you try to write into the file using FileOutputStream and if file exists with data, a blank new file is created — we lose the data (be careful while opening a file using OutputStream).
⚠ WARNING:
If file already exists, Java creates a brand new empty file, and old data is deleted.
This is called truncation.

Question:-Why does Java delete file contents when using FileOutputStream?
Because by default FileOutputStream operates in overwrite mode.
If you want to append instead of deleting, you must use:
FileOutputStream fos = new FileOutputStream("data.txt", true);
true → append mode


Serialization (Doubt)

Serialization:
It is the process in which the state of the object is converted into a byte stream so that it can be saved into the file system or it can be passed over the network.
This will be useful in case of distributed applications.

Question:- Why convert into a byte stream?
Because only bytes can be:
1.Saved into a file
2.Sent over a network
3.Stored in a database
4.Sent between different JVMs
So serialization is used in:
1.Distributed systems (RMI, Microservices)
2.Saving object state permanently
3.Sending object data over networks

⭐ Why do we need Serialization?
Objects live in RAM, which is temporary.
If program ends → objects are destroyed.
=====Serialization helps to:=======
Save object permanently into a file
Transfer object to another machine
Store object state for later use
Example:
Saving a Student object into student.ser file.

⭐ Internal Working
When you serialize an object:
All the instance variables are converted into bytes
Bytes are written to a file or sent to network
Constructor does not run during serialization
Static and transient variables are NOT saved.

Steps for Serialization:
Step1:The object of a class which we want to serialize — that class must implement Serializable interface.
EX:
class Student implements Serializable {
    int id;
    String name;
}

Step2:Create an object of FileOutputStream and associate it with the file.
This connects to the file where you want to write bytes.
EX:
FileOutputStream fos = new FileOutputStream("student.ser");

Step3:Create an object of ObjectOutputStream and associate it with FileOutputStream object.
This stream converts the object → byte stream.
EX:
ObjectOutputStream oos = new ObjectOutputStream(fos);

Step4:Invoke writeObject method of ObjectOutputStream class; to that method pass an object of a class which we want to serialize.
This method writes the object into the file in byte format.
EX:
oos.writeObject(studentObj);
Step5:Close the resources.
oos.close();
fos.close();

Deserialization

Deserialization:
It is the process of converting byte stream into object form.
Byte Stream  →  Object
It helps in:
Reading stored objects from files
Receiving objects through network

Steps for Deserialization:

Step1:The object of a class which we want to deserialize — that class must implement Serializable interface.

Step2:Create an object of FileInputStream and associate it with the file.
This reads the byte stream from file.
FileInputStream fis = new FileInputStream("student.ser");

Step3:Create an object of ObjectInputStream and associate it with FileInputStream object.
This converts byte data → object data.
ObjectInputStream ois = new ObjectInputStream(fis);

Step4:Invoke readObject method and type cast to appropriate reference type.
This returns an object in Object type.
So type-casting is required.
Student s = (Student) ois.readObject();

Step5:Close the resources.
ois.close();
fis.close();