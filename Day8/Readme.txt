Hash code and equals methods :
Any object which needs to be added in any collection class which uses hashing techniques must appropriately implement (override) hashCode and equals methods.
These two methods are of Object super class.
Question:Why hashCode() and equals() must be overridden?
When we store objects in HashSet, HashMap, HashTable, LinkedHashSet, or any collection that uses hashing, Java must decide WHERE to store the object.
To do that, Java uses:
hashCode() → to find the bucket
equals() → to check if two objects are equal inside the bucket
Both methods come from java.lang.Object, the super class of all classes.

Signature of hashCode
public int hashCode();

hashCode gives us the right bucket where the object can be found.
Appropriate implementation of hashCode is necessary to reduce number of comparisons so that performance will be improved.
So hashCode controls WHERE object is placed.
⭐ Benefits of correct hashCode() implementation
✔ Faster searching
✔ Less comparisons
✔ Fewer collisions
✔ Better performance of HashMap / HashSet

Question:Why override hashCode()?
Default hashCode() gives memory-based hash → different objects always get different buckets.
But in real-world, you want logical equality, e.g.:
Two Student objects with same roll number should be considered SAME.
For that, you must override hashCode() to generate a logical hash.
Syntax for equals

@Override
public boolean equals(Object o){
    Student s = (Student)o;
    return this.name.equals(s.name); // type casting
}

return this.name.equals(o.name); // super class does not know anything about subclass, that means name not found because Object class has no name variable
	
16 buckets:
What does “16 buckets” mean?
HashMap, HashSet use 16 buckets by default when created.
Example:
HashMap map = new HashMap();  // default 16 buckets

For objects to be used in collection with hashing techniques must appropriately override hashCode and equals methods of Object super class.

Multithreading:
Ability to do multiple tasks simultaneously within a process.
Multithreading = ability of a program (a single process) to run multiple threads (independent paths of execution) at the same time.
Why it matters: it lets a program do work concurrently (e.g., update UI while downloading, handle many network requests, perform background tasks). It improves CPU utilization and user experience.

Thread:
Smallest execution path within a process.
It can also be defined as independent path of execution within a process.
It is used to improve performance by minimizing idle time of CPU.
A better user experience.
Gaming apps.

Java supports multithreading by following two ways:
1.extending Thread class
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("In run()");
    }
}
MyThread t = new MyThread();
t.start(); // creates a new OS/VM thread and calls run() on it
start() creates a new thread and then JVM calls run() on that thread.
run() contains the task you want the thread to execute.

Important:
start() creates a new thread
JVM internally calls run()
❌ Never call run() directly

2.implementing Runnable interface:
Why Runnable is better?
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Task running");
    }
}
Thread t = new Thread(new MyTask());
t.start();

Why Runnable is better?
✔ Supports multiple inheritance
✔ Better design
✔ Used in real projects
Both Thread class and Runnable interface are from java.lang package.

Steps:
Step1:Create a class:— either extends Thread or implements Runnable.
Extend it from Thread class or implement Runnable interface
Step2:Override run method
Step3:-Create an object 
Ex:-Extend Thread:
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("In run()");
    }
}
Ex-Implement Runnable
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Task running");
    }
}

Extend Thread:-MyThread t = new MyThread();
Implement Runnable:-Thread t = new Thread(new MyTask());
Step3:-invoke start method

Example:
package org.ycpait.multythreading;
public class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("In Run()");
    }
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();
    }
}
Thread Properties
🔸 Thread Name
Thread.currentThread().getName();
Default names:
main
Thread-0

You should never ever call run() method directly; instead we should call start() method which creates a separate thread of execution.
1.Each thread by default is assigned a name which we can retrieve by calling getName() method.
Name: each thread has a name (getName()), e.g., Thread-0, main. You can set a name via constructor new Thread(runnable, "worker-1").

2.Each thread is also assigned a priority.
Priority is also a number Range from 1 to 10 where 1 means min priority and 10 means max priority.
Priority is a way of giving performance preference for execution.
We can get the priority by invoking getPriority() method.

By default priority value is 5.

Execution of thread is completely under the control of JVM.
Which thread will execute and for how long is decided by JVM but every thread which is started will be executed for sure.
JVM can decide to switch context from one thread to other. Each thread remembers its own context and resumes accordingly.

Thread Life Cycle:
NEW — created but not started (new Thread(...)).
RUNNABLE — ready to run or running (in JVM terms both ready+running are often under RUNNABLE).
BLOCKED — waiting for a monitor/lock (e.g., trying to enter synchronized block held by another thread).
WAITING — waiting indefinitely for another thread to do something (using wait(), join() without timeout, or LockSupport.park()).
TIMED_WAITING — waiting with timeout (e.g., sleep(ms), wait(ms), join(ms)).
TERMINATED — finished execution (run() completed or thread stopped).

In Java by default two threads are created:
Main thread
Garbage Collector thread (daemon thread)
In web applications, multiple requests are given by multiple clients; for each request a new thread is created by web container.

Correct sequential :-
Thread[A nascent thread,5,main]
Why calling start() twice causes IllegalThreadStateException
Step 1: First start()
th.start();

What happens:
Thread state: NEW → RUNNABLE
JVM creates a new thread
JVM calls run() internally
So now the thread is already started.

Step 2: Second start()
th.start();   // again


Now JVM checks:
❗ This thread is not in NEW state anymore
It is already RUNNABLE or TERMINATED
So JVM throws:
❌ IllegalThreadStateException
Because:
A thread can be started only once in its lifetime.

Important :
Explanation: In Java, it is not possible to restart a thread that has already been dead.


✅ Common Thread Methods
Method	Use
start()	Start thread
run()	Code executed by thread
sleep(ms)	Pause thread
join()	Wait for another thread
setPriority()	Change priority
currentThread()	Get running thread

Race Condition :
When multiple threads are trying to access same resource at the same time it leads to race condition which leads to data inconsistency.
Ex:
class Counter {
    int count;
    void increment() { count = count + 1; } // not atomic!
}
To avoid race condition we use the concept of synchronization.

Synchronization:
The idea of synchronization: each object in Java has a lock associated with it.
And each lock has a key associated.

When a thread accesses a resource by invoking any method on that object, that thread acquires the lock of the object, which is said to be the owner of the monitor.

The lock is mutually exclusive.
Hence no other thread is allowed to access the resource at the same time.

Java object locks come into picture only if we have the synchronized method.
We apply lock to the resource by synchronizing using synchronized keyword.

Example:
synchronized void increment() {
    count++;
}

Inter-thread Communication :
These methods are on Object/belong to Object class
Threads communicate with each other by using following three methods:
wait()
notify()
notifyAll()

These methods are present in Object super class.

Make sure to call these methods on the object by a thread which is owner of the monitor; otherwise an exception is generated.

Invoking wait() method moves the thread from Running state to Waiting state.

Invoking notify() or notifyAll() moves the thread from Waiting state to Ready-to-Run state.

When we use wait() in a method and method is not synchronized it gives exception IllegalMonitorStateException.

wait() method releases the lock and goes to waiting state unless some other thread notifies the waiting thread by invoking notify() or notifyAll().
If notification is not sent, thread in waiting state will remain in waiting state forever.
Hence make sure to invoke notify() and notifyAll() appropriately.

Important:

sleep() does NOT release the lock

wait() DOES release the lock

Thread Starvation :

Thread starvation is the process in which a thread with lower priority might never get chance to execute.
As a developer we must make sure to avoid this.

When:
Low priority thread never gets CPU
High priority threads dominate
⚠ Avoid by:
✔ Proper priority
✔ Fair design

yield() method/Static method:

yield method is used to give control back from current executing thread
Inappropriate creation of threads decreases performance.

Functional Interface added in JDK 8:

java.util.function

Name               Argument            Return          Method
------------------------------------------------------------------
Predicate<T>          Y               Boolean          test()       (filter)
Function<I,O>         Y                  Y             apply()      (map)
Supplier<T>           N                  Y             get()
Consumer<T>           Y                  N             accept()

What is Predicate?
Predicate<T> → boolean test(T t)
It always returns true or false.

What is Function?
Function<T, R> → R apply(T t)
It converts one type to another


Imperative style of programming:

In which a developer needs to implement step-by-step process to get the result; in other words developer is focusing on what he wants and how it is to be done.

Declarative programming:

In which developer only declares what he wants and does not implement how.
To implement declarative programming we use lambda expressions in Java.