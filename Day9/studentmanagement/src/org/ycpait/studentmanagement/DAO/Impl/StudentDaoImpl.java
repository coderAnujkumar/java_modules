package org.ycpait.studentmanagement.DAO.Impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.ycpait.studentmanagement.Exception.StudentNotFoundException;
import org.ycpait.studentmanagement.entity.Student;

public class StudentDaoImpl {
	private List<Student> students;
	public StudentDaoImpl() {
		this.students=new ArrayList<Student>();
	}
	public void save(Student s) {
		this.students.add(s);
	}
	public List<Student> findAll(){
		return students;
	}
	public Student findOne(int rollNumber) throws StudentNotFoundException {
		
      	 // search student in an array;
      	for(Student foundSudent:students) {
      		if(foundSudent!=null) {
      			// if student roll from array is eq to accept 
      			if(foundSudent.getRollNumber()==rollNumber) {
      				return foundSudent;
      			}
      		}
      	}
      	
              	StudentNotFoundException e=new StudentNotFoundException("Student with roll number "+ rollNumber +" not found!");
                  throw e;
       
          
      	}
	public void DeleteOne(int rollNumber) throws StudentNotFoundException {

	    Iterator<Student> i = students.iterator();
	    boolean found = false;

	    while (i.hasNext()) {
	        Student studentToDelete = i.next();

	        if (studentToDelete.getRollNumber() == rollNumber) {
	            i.remove();
	            found = true;
	            System.out.println("Student deleted successfully!");
	            return;    // exit the method after deleting
	        }
	    }

	    // If not found after checking all students
	    throw new StudentNotFoundException(
	        "Cannot delete. Student with roll number " + rollNumber + " not found!");
	}

	

}
