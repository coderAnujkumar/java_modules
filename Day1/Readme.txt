Java is a case sensitive identifier: user define name given too variable, method, package, interface,
Classname must be meaning full. 
can we do that ——————————should we do that 
     Class a{}              class student{}
Rules for identifier
1 a keyword can not be identifier
2 identifier name can not contain (space, special character)
3 identifier Can not start with a digit.  Eg: 54speed
4 identifier can be combination of alphabets ,digit,underscore (_). Ex A15 identifier can be of any length.
Naming Convantion 
1. Class: First letter of the class name should be in upper case. Ex class Hello{}
2. If class consist of more than one word first letter of each word should be in uppercase Ex class HelloWorld{}
3. java class should be a noun.

class HelloWorld{
    public static void main(String[] arg){

    }
}

if you make source code change you must re compile the code 


.class is created only when no syntaxticaly error in source code 
System and String are both build in Classes

make new file DemoVariable.java
class DemoVariable {
    public static void main(String[] args) {
        
    }
}


variable : is a named Contaner in a memory Which Can stored a value And the value Can we Change (Value can vary(change))
TO declare a variable in java use Following syntax
--    data_type name_of_variable;

java offers following 8 perimitive DataType:

Store whole number
1. byte
2. short
3. int   
Ex  int rollNumber=10;
4. long
Store Decimal value Ex 3.14,4.5 ...
5.float  
Ex  float salary=100000.29;
6. double
A single character in single qouts('')  Ex 'A','a'
7. char
IS for store True or False
8. boolean


// comment single line
/*  ....
.... multiple line comment
*/


convention for Variable name (camel case):
variable name should be small and meaningfull
first latter of first word should we in small case if variable is consist of  multiple word except first word(letter) of each word should we in Uppercase.
Ex; rollNumber


when we use float it give error to solve we use (f);
Ex float finace=33.33f;     (typecast)

(gives error)
booleab=n b=false;
int a=10;
b=a;   (convention error;)

long a=10;
int b=20;
a=b;   run fine
b=a;  gives error;
b=(int)a;  (know run fine)   (typecasting)

narrowing:   big cantainer ko small contain krrhe hai  Narrowing conversion in Java, also known as explicit type casting or downcasting, involves converting a larger data type to a smaller data type.

Widening:

long l=10;
int a=20;
a=(int)l;  //narrowing  explicitly happens
l=a   //widening  implisitly happens

Method :
access_specifier return_type name_of_method(argument/s if any){}


access_specifier is optional not mendatery

1. Method name should start with a varb
ex display, calculate, except, print
2. method name also consist by varb followed by noun
Ex calculateSalary(),getName(), setId()...
3. first letter must be in lower case other fisrt letter must in upper case
Ex calculateSalary()
4. we can do method end with Semicolon (;).

void print(){}  //(not_acceptable)

void printName(String name){} 


In java One method can not define in Another method

java is a staticaly typed language : compiler must know what types define
Method is executed only when if it is invoke (called)

Operator: Which perform operation on oprands
Assigment Operators: (=) Ex age=10;
Relational Operator  Ex >,<,<>,!=,==,>=,<=  always give boolean value
Arthmatics Operator : +,-,*,/,%



Note:
Int Can not converted to boolean
Ex if(age){}  // error 

In java for any conditional expression value must result into boolean type if not compilation error occurs.
if we have one statemnet in if block, if else block , else block writing {} not optional ;

Switch case :

Switch(number){
    case 1:
        system.out.println("One");
        break;
    case 2:
        system.out.println("Two");
        break;
    case 3:
        system.out.println("Three");
        break;
    default:
        system.out.println("INCORRECT");
        break;
}

it is mendotry to write break after each case but execturion of cases will happen till the time first break is encountered this procces is (fallthrough)
Use case of Switch case is
- Menu Driven 

IDEs :
Ide offer following Futures 
1. indentation
2. Auto Complition of Code
3. Curly brace maching
4. colour highlighting 
these futures help dovelopers to write code Quickly with less efforts and time will working on real project you prefferd using IDE In the world of java follwing are populaor IDEs
1.Eclipse
2.System
3.Intellij
4.netbeans

uses of IDE hides lot of complex
the moment you save the source code auto compilation happens;
LOOP

For LOOP  
for(int i=1;i<=2;i++){}   basic forloop


Assigment:
WAP to declare a variable of type int and print number of digit in it.
Ex:-
I/P=678
O/P=3
WAP to declare a variable of type int and print reverse number .
678 I/P
876 O/P
WAP to declare a variable of type int and print skipping Zero it.
