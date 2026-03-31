package in.softronix.dao;

import java.util.List;

import in.softronix.entity.Employee;

public interface EmployeeDao {
	
public String insert(Employee employee);
	
	public Employee search(Integer eid);
	
	public String update(Employee employee);
	
	public String delete(Integer eid);
	
	public List<Employee> getAllEmp();

}
