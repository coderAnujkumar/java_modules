package org.ycpait.studentmanagement;

import java.util.Comparator;

import org.ycpait.studentmanagement.entity.Student;

public class SortByName implements Comparator<Student>{

	

	@Override
	public int compare(Student o1, Student o2) {
		// TODO Auto-generated method stub
		return o1.getName().compareTo(o2.getName());
	}
	

}
