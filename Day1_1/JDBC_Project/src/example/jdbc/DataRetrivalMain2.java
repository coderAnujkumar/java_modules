package example.jdbc;

import java.util.Collection;

public class DataRetrivalMain2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
DaoInterface<Student, Integer> daoRef = new StudentDao();
Collection<Student>allStudents = daoRef.getAll();
for(Student st: allStudents) {
	System.out.println(st);
	}

	allStudents.stream().forEach(student->System.out.println(student));

	Student std=daoRef.getOne(101);
	if(std!=null){
		System.out.println(std);
		}
	else {
		System.out.println("Student with given Id does not exit.");
	}
	
	
	}
	}
