package example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Employee_Master")
public class Employee {
	@Id
	@Column(name="emp_no")
	private Integer empno;
	@Column(name="emp_name")
	private String  name;
	
	@Column(name="emp_sal")
	private float salary; 

	public Employee() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", name=" + name + ", salary=" + salary + "]";
	}

	public Integer getEmpno() {
		return empno;
	}

	public void setEmpno(Integer empno) {
		this.empno = empno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public Employee(Integer empno, String name, float salary) {
		super();
		this.empno = empno;
		this.name = name;
		this.salary = salary;
	}


}
