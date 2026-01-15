import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Demo {
public static void main(String[] args) {
//	Project p=new Project();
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
//	} catch (ClassNotFoundException e) {{\
		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//	String names="Mumbai";
//	Class cStr=names.getClass();
//	Field[] f=cStr.getDeclaredFields();
//	for(Field f1:f) {
//		System.out.println(f1.getName());
//	}
//	String names="Mumbai";
//	Class cStr=names.getClass();
//	Field[] f=cStr.getDeclaredFields();
//	for(Field f1:f) {
//		System.out.println(f1.getName()+"\t \t"+ Modifier.toString(f1.getModifiers()));
//	}
	String names="Mumbai";
	Class cStr=names.getClass();
	Method[] ms = cStr.getDeclaredMethods();
	for(Method m: ms) {
		System.out.println(Modifier.toString(m.getModifiers())+" "+ m.getReturnType()+" "+ m.getName());
	}
}
}
