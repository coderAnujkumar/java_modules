import java.util.HashSet;
import java.util.Set;

import org.ycpait.studentmanagement.entity.Student;

public class DemoHashCodeEquals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Student> stu = new HashSet<Student>();
		Student s1= new Student("Anuj",98);
		Student s2= new Student("Anuj",98);
		stu.add(s1);
		stu.add(s2);
		
		System.out.println("size of element : " + stu.size());
		System.out.println(stu.toString());
		
	}

}
