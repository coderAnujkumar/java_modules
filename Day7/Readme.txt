Character hierarchy
Java provides two different types of I/O streams for file handling:
Reader          Writer
   ^               ^
   |               |
   |               |
FileReader      FileWriter


This character hierarchy is used for plain text documents.

Byte hierarchy → used for reading binary files like images, audios, videos.

All the classes from the IO package are good to use if we don't want to work with multiple threads, because all methods are blocking calls.
We cannot perform intensive read/write operations.
To overcome this drawback, Java introduced a new group of classes in a completely new package known as java.nio, which stands for non-blocking I/O.




Collection Framework :
->Java Collection Framework is a set of classes and interfaces that helps
you store and manage groups of data efficiently.
->It is present in the java.util package.

Why Collection Framework? (Why not arrays?)
Arrays are useful, but they have many limitations.
Drawbacks of array:

1.Size of the array is fixed; it cannot grow or shrink dynamically.
2.To insert a new element or to remove existing element from array is very difficult and time-consuming.
3.Index of the array starts with zero.
4.Array can hold similar (homogeneous) types of elements.

Java offers implementation of data structures using Collection Framework.
All the classes and interfaces are present in java.util package.

LIST:
A List is:
Ordered
Allows duplicates
Allows index-based operations
1.ArrayList

List cities;
cities = new ArrayList();
System.out.print(cities.size());
System.out.println();
cities.add("MUMBAI"); // adding element at the end
cities.add("pune");
System.out.println(cities);
System.out.println(cities.size()); // gives length of cities
cities.add(1,"delhi"); // it shifts remaining values one position forward
Ex:-[MUMBAI, delhi, pune]
System.out.println(cities);
System.out.println(cities.get(0));
System.out.println(cities.remove(1));  // remove element from given index


ArrayList can grow and shrink.

cities.clear();
System.out.println(cities.size()); // gives size as zero

List is a collection which allows duplicates.
Generics were introduced in JDK 1.5.
It is strongly recommended to use collection classes with generics to make collections type-safe.
What is generics?
Generics allow collections to store only one specific type safely.
Collection without generics is known as raw type. Although it is allowed, it is not recommended.
List<String> cities = new ArrayList<>();

Example of raw type:

cities.add(10); // boxing primitive to wrapper because List can store only objects

Sorting
Collections.sort(cities);
If we do sorting in a List with different data types like:

["Mumbai","Delhi",10]


It gives error at runtime:

Collections.sort(cities); // not possible


Exception name: ClassCastException.

Collection without generics can create runtime issues.
We must avoid it by catching errors at compile time, therefore we use generics.
Collection with generics does not create runtime issues.

Which one is the correct way to iterate over elements in an ArrayList?
✅ 1. Using for-each loop (Most common in MCQs)
ArrayList<Integer> list = new ArrayList<>();

for(Integer x : list) {
    System.out.println(x);
}

✅ 2. Using normal for loop (index based)
for(int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}

✔ Correct because:

ArrayList supports random access using index

get(i) is allowed

✅ 3. Using Iterator
Iterator<Integer> it = list.iterator();

while(it.hasNext()) {
    System.out.println(it.next());
}





Vector:
List<String> arr;
arr = new Vector<String>();
Thread-Safe (Synchronized) → Main Difference from ArrayList
This is the most important point.
Vector is synchronized, meaning:
Only one thread can access Vector at a time
It is thread-safe
Safe to use in multithreading
ArrayList is not synchronized (not thread-safe).
Because of synchronization, Vector is:
Slower than ArrayList
But safe for multithreaded environments

✔ 5. Legacy Class (Old)
Vector is an old class from Java 1.0
ArrayList came later in Java 1.2 with better performance.
Today, Vector is rarely used because:
ArrayList is faster
More modern
Synchronization can be handled differently (Collections.synchronizedList)
⭐ 4. Common Vector Methods (works same as ArrayList)
Add element:
arr.add("Mumbai");
Add at index:
arr.add(1, "Delhi");
Get element:
arr.get(0);
Remove element:
arr.remove(1);
Get size:
arr.size();
Clear all elements:
arr.clear();

⭐ 5. Why Vector is Not Recommended Today?
Because it is slow.
Reason:
Every method is synchronized:
Example:
public synchronized boolean add(E e)
Synchronization makes it thread-safe but very slow.
Modern applications use:
ArrayList (fast)
CopyOnWriteArrayList (thread-safe + modern)

⭐ 6. When should you use Vector?
Use Vector only when:
You work with older Java code
You specifically need synchronized list
Multiple threads access list at same time
Otherwise → use ArrayList.
(Same as ArrayList)

Set:

No index, no duplicates, unordered.
Meaning:
You cannot access elements using get(0)
You cannot insert at a specific index
Order cannot be controlled by position

Set<String> cities;
cities = new HashSet<String>();
cities.add("Mumbai");
cities.add("pune");
cities.add("Delhi");
System.out.println(cities.size());

No Duplicates
Set stores unique elements only.
Example:
cities.add("Mumbai");
cities.add("Mumbai"); 
Second time "Mumbai" will be ignored.
Set automatically ensures:
No repeated values
Only unique entries are stored

contains()
Returns true if value is present, else false.

System.out.println(cities.contains("Mumbai"));

Using enhanced for-loop:

We can iterate over collection from beginning to end sequentially.
We cannot modify collection in this loop (cannot remove elements).

If we want to iterate and remove elements from collection while iterating, we should use an Iterator.

Iterator:

It is an interface present in java.util package.
This interface is implemented by respective collection classes.

Question:-Why do we need an Iterator?
Some loops cannot modify a collection while iterating, especially:
Enhanced for-loop (for-each)
Simple for-loop on Sets
They throw:
ConcurrentModificationException

Iterator<String> itr = cities.iterator();

while(itr.hasNext()) {
    String city = itr.next();
    if(city.equals("Delhi")) {
        itr.remove();   // ✔ Safe removal
    }
}

Steps to use iterator:
Obtain the Iterator object by invoking iterator() method on the collection object.
Write a loop to check if collection has next element using hasNext().
Example:
while(i.hasNext()) {

}

Get the next element using next() method.
Optionally remove a specific element from collection using remove() method.
Iterator has 3 methods:
hasNext()  
Checks if there is another element to read.
Returns:
true → more elements available
false → no more elements

next()
Returns the next element in the collection.
Moves the cursor forward.

remove()
Safely removes the current element returned by next().
Only safe way to remove during iteration.

Comparable interface:
Question:What is Comparable?
Comparable is an interface used to define the natural (default) sorting order of objects.
It is an interface.
It is from java.lang package.
It has one abstract method:
Syntax:
public int compareTo(T o)
This method compares current object (this) with another object (o).
It returns:
Negative value → this < o
Zero → this == o
Positive value → this > o
This interface is used to define natural sorting order for a class.
⭐ Example of Comparable
class Student implements Comparable<Student> {
    int id;
    String name;

    public int compareTo(Student s) {
        return this.id - s.id;  // natural sorting by id
    }
}
❗ Limitation of Comparable
A class can have only one natural sort order.
Example:
If Student class uses compareTo() to sort by id,
You cannot sort by name using Comparable.
So, how do we sort in different ways?
👉 Use Comparator (explained below)

Map
A Map stores data in the form of key–value pairs.
HashMap Features
✔ Stores data as key-value pairs
✔ Keys must be unique
✔ Values can be duplicate
✔ Fast performance (O(1) average)
✔ Unordered (no fixed order)
Example:

Map<Integer,String> cities;
cities = new HashMap<Integer,String>();
cities.put(22,"mumbai");
cities.put(33,"bangalore");
cities.put(11,"Delhi");

System.out.println(cities);
System.out.println(cities.size());
System.out.println(cities.get(22));
System.out.println(cities.containsKey(11));
System.out.println(cities.containsValue("mumbai"));

// duplicate key not allowed
cities.put(11, "goa"); // replaces Delhi
System.out.println(cities);

cities.put(20, "mumbai");
System.out.println(cities);

cities.remove(11);
// cities.clear();
Duplicates in Map
❌ Duplicate keys are NOT allowed
If you insert key again, it replaces old value.
cities.put(11, "goa");
Old value "Delhi" is replaced with "goa"
✔ Duplicate values are allowed
cities.put(20, "mumbai");
Now map may contain "mumbai" twice (with different keys).
⭐ Removing an entry
cities.remove(11);
⭐ Clearing the map
cities.clear();

System.out.println(cities);


Comparable vs Comparator

Using Comparable we can provide only one sorting algorithm for a specific class.

But in real world, we might want to sort object of the same class by multiple criteria
(example: sort Student by name, or by age, or by marks)

To do so, Java offers Comparator.
Real-world objects often need multiple sorting options.
Example:
Sort students:
by name
by marks
by age
by city
Comparable allows only one.

Comparator allows unlimited sorting methods.
Comparator:
It is an interface
It is from java.util
It has one abstract method (compare)
Comparator gives additional sorting algorithms
Comparator is a functional interface
Example:

Collections.sort(students, new SortByName());


(JDK 8 example using separate class)

Using lambda:
Collections.sort(students, (s1, s2) -> s1.getName().compareTo(s2.getName()));

java.util.Date
Date d = new Date();
System.out.println(d);

SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

// Date to String
String strDate = df.format(d);
System.out.println(strDate);



## hashtable
Hashtable class implements Map interface. 
Hashtable<Integer, String> ht = new Hashtable<>();
ht.put(1, "A");

(b) Hashtable class extends the Dictionary class. 

Dictionary is an abstract class in Java.
Hashtable is a subclass of Dictionary.

Object
  ↑
Dictionary
  ↑
Hashtable

(c) Hashtable class implements Cloneable interface.

Hashtable<Integer,String> copy =
    (Hashtable<Integer,String>) ht.clone();


✅ What is Deque Interface?

Deque = Double Ended Queue

It allows insertion and removal from both ends:

Front

Rear

Example implementations:

ArrayDeque

LinkedList



✅ What is Hashtable in Java?

Hashtable is a class in Java used to store data in key–value pairs.

It is part of Java Collections Framework and implements the Map interface.

Hashtable<Integer, String> ht = new Hashtable<>();
ht.put(1, "Apple");
ht.put(2, "Banana");

✅ Important Points About Hashtable
🔹 1. Stores data as Key–Value pairs

Like:

Key	Value
1	Apple
2	Banana

Keys are unique, values can be duplicate.

🔹 2. Implements Map Interface

So it supports methods like:

put()

get()

remove()

containsKey()

size()

🔹 3. Extends Dictionary Class (Legacy)

Class hierarchy:

Object
  ↑
Dictionary   (abstract, legacy)
  ↑
Hashtable
  ↑
Properties


So:

Hashtable extends Dictionary

Properties extends Hashtable

🔹 4. Synchronized (Thread-Safe)

✔ Hashtable is thread-safe
✔ Only one thread can access at a time

This makes it:

Safe in multi-thread programs

❌ Slower than HashMap

🔹 5. Does NOT Allow Null Key or Null Value

❌ This will throw NullPointerException:

ht.put(null, "Hello");   // ❌ error
ht.put(1, null);        // ❌ error


This is a very important exam point.

🔹 6. Uses Hashing Technique

Data is stored using:

hashCode()

bucket concept

So:
✔ Fast searching
✔ Fast insertion
✔ Fast deletion

Average time complexity: O(1)

🔹 7. Implements Cloneable and Serializable

So Hashtable can be:

✔ Cloned using clone()
✔ Written to file (serialization)
