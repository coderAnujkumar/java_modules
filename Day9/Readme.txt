Stream API:
It was introduced in jdk 8.
Stream is used to process collection of data.
Streams dont change existing collection.
Stream is present in java.util.stream package.
Streams are evaluated lazily 


Steps to use Streams
1. Create Streams from source by invoking Stream method of the source. Source can be collection , array , String.
2. invoke one or many intermediate operations based on bussiness requirment 
3. invoke a terminal operations and get the result.
4. once streams is used (consumed)can not be reused again any attems to do so genrate a exception 

✅ Why Streams?

Without Stream:

List<String> result = new ArrayList<>();
for(String c : cities){
    if(c.startsWith("M")){
        result.add(c);
    }
}

With Stream:
List<String> result = cities.stream()
                            .filter(c -> c.startsWith("M"))
                            .toList();
✔ less code
✔ more readable
✔ supports chaining

Filetr accept predicate lambda why filter use to filter elements


intermediate operations:

Any operations that returns Stream is known as intermediate operations
Ex: Filter operation,Map operation

Terminal operation
any operation that returns final result (other than streams) is known as terminal operation
Ex: ToList,

//Day9
//		source type is list of String and result type is also list of string we use pridicates 

Step 1: Create Stream From Collection:
EG:-  cities.stream();

		Stream<String> streamCities=cities.stream();

Step 2: Intermediate Operations
Operations that return Stream again
Examples:
filter()
map()
sorted()
distinct()
limit()

		Stream<String> Filterstream=streamCities.filter(c->c.startsWith("M"));

Step 3: Terminal Operation
Ends stream and gives final result
Examples:
toList()
forEach()
count()
collect()
findFirst()
anyMatch()

		List<String> l1=Filterstream.toList();

		for(String city:l1) {
			System.out.println(city);
		}

		System.out.println("=========================");

		//If city length is 5 se jada hai to  
		Stream<String> Citieslength=cities.stream();
		Stream<String> Filterstreamlength=Citieslength.filter(l->l.length()>=5);
		List<String> l2=Filterstreamlength.toList();
		for(String city:l2) {
			System.out.println(city);
		}
		
//		source type is list of String and result type is also list of Integer we use Function. 
		Citieslength=cities.stream();
		Stream<Integer> Filterstreamlength1=Citieslength.map(s->s.length());
		List<Integer> lengt=Filterstreamlength1.toList();
		for(Integer city:lengt) {
			System.out.println(city);
		}
		
		
//		Shoerter way  This is the most apropriate way amy developer do code like this in prodution.
//		Same Question length.
		lengt=cities.stream()
				    .map(s->s.length())
				   .toList();
		// same question above in better way.
				l1=cities.stream()
		                   .filter(c->c.startsWith("M"))
		                   .toList();
		// same Question above length greater than 5 		
				l1=cities.stream()
						.filter(l->l.length()>=5)
						.toList();
		
		
Reflection:
is the process of inspecting ,finding information about class ,method, field, this is tipicaly done in following use cases:
1. tools providers Ex: eclips, frameworks, spring, hibernet, use this technique.

2.There is a special class offerd by java known as Class which is in lang package which offers diffrenet methods to finds information about class class Ex name of the class ,field of the class ,constructor of the class ,
Class is a class
class is a keywords 

Project p=new Project();
	Class c = p.getClass();

invoke getClass method on object of any class whos information we want to find.

String name = c.getName();
	System.out.println(name);
	Method[] m = c.getMethods();
	for(Method m1: m) {
		System.out.println(m);
	}
Project p=new Project();
//	Class c = p.getClass();
//	
//	String name = c.getName();
//	System.out.println(name);
//	Method[] m = c.getMethods();
//	for(Method m1: m) {
//		System.out.println(m1);
//	}
	
//	try {
//		Class c1= Class.forName("Project");
//	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
	String names="Mumbai";
	Class cStr=names.getClass();
	Field[] f=cStr.getDeclaredFields();
	for(Field f1:f) {
		System.out.println(f1.getName());
	}
Method is a class ,
//	String names="Mumbai";
//	Class cStr=names.getClass();
//	Field[] f=cStr.getDeclaredFields();
//	for(Field f1:f) {
//		System.out.println(f1.getName());
//	}


3. Anotation processing


Reflection API in java is present in java.lang.Reflect package
use Reflection only when needed unneccessery uses of Reflection must be stricly avoided 

Modifier is a class coming from java.lang
String names="Mumbai";
	Class cStr=names.getClass();
	Field[] f=cStr.getDeclaredFields();
	for(Field f1:f) {
		System.out.println(f1.getName()+"\t \t"+ Modifier.toString(f1.getModifiers()));
	}


DAO
Data Access Object: It is a design pattern used to interact with data storage from a Java application.
Data storage can be in memory, file system, or database.
We implement this pattern by writing a Java class responsible for CRUD operations:
C – Create → Inserting
R – Read → Selecting
U – Update → Updating
D – Delete → Deleting

For each entity, we write a separate DAO class.


Naming Convention for DAO Class:
1.Entity name followed by DAO followed by Implementation.
Example: StudentDaoImpl.java

IMPL = Implementation
EG StudentDaoImpl.java
	EmployeeDaoInpl.java
2.DAO class should be in its own package.

for StudentManagementpp.java we will create package like 
org.ycpait.StudentManagementpp.dao.impl

Stream Operations
filter()
map()

Terminal Operations:
toList()
findFirst()
forEach()

Constructor Chaining

One constructor calling another constructor. is called constructor Chaining
Example: child class constructor calling parent constructor.

Rules for Java Files

It can contain zero or one package statement. If present, it must be the first statement.

It can have zero or many import statements followed by class, enum, or interface definitions.

A Java file can contain only one public class/interface/enum, but any number of non-public classes/interfaces/enums can be present.

Comments can appear anywhere.
Cannot write class before package/class before import
Static :-class property
		call by class
this-> reference for current object
		pass to instance method
In static method,cannot Access non-static because in non-static this required & it is not present in static.
can not make static reference to non-static fields:
Synchronization: lock the resource/object locked by Synchronized beyond degreat performance increase Data Consistancy
At a time one will access for particular time . "java.lang package"
Imp method of object : get,wait,notify,notifyAll
->serializable is marker interface
-> every object is subclass of object superClass

clone() Method of Object Super Class

This method allows us to create a clone (copy of an existing object).

The object that needs to be cloned must implement the Cloneable interface.
-Cloneable interface is from java.lang package.
It is a marker interface.

Cloneable gives you shallow copy / helps you to create shallow copy.
Deep copying must be explicitly done by the developer of the class.