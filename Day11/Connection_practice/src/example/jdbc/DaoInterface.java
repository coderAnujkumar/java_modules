package example.jdbc;

import java.util.List;

public interface DaoInterface {
	public boolean insert(Employee emp);
	public boolean update(Employee emp);
	public boolean delete(int id);
	public Employee get(int i);
	List<Employee> getAll();
}
