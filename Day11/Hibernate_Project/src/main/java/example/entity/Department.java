package example.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Department_master")
public class Department {
	@Id
	@Column(name="dept_no")
	private Integer deptno;
	@Column(name="dept_name",length=20)
	private String name;
	@Column(name="dept_loc")
	private String location;
	@OneToMany(cascade=CascadeType.ALL)
	@JoinColumn(name="dept_id")// it is the foreign key column referred from Chilled  
	private List<Employee> employee_list;
	public Department() {
		// TODO Auto-generated constructor stub
		employee_list = new ArrayList<>();
	}
	public Department(Integer deptno, String name, String location, List<Employee> employee_list) {
		super();
		this.deptno = deptno;
		this.name = name;
		this.location = location;
		this.employee_list = employee_list;
	}
	public Integer getDeptno() {
		return deptno;
	}
	public void setDeptno(Integer deptno) {
		this.deptno = deptno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public List<Employee> getEmployee_list() {
		return employee_list;
	}
	public void setEmployee_list(List<Employee> employee_list) {
		this.employee_list = employee_list;
	}
	@Override
	public String toString() {
		return "Department [deptno=" + deptno + ", name=" + name + ", location=" + location + ", employee_list="
				+ employee_list + "]";
	}
	//Providing an additional utility method that allows users to add a single 
	// employee at a time.
	
	public void addEmployee(Employee emp) {
		employee_list.add(emp);
	}

}
