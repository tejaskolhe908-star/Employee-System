package in.softronix.service;

import java.util.List;

import in.softronix.entity.Employee;

public interface EmployeeService {
	
	public String insertEmployee(Employee employee);
	
	public Employee searchEmployee(Integer eid);
	
	public String updateEmployee(Employee employee);
	
	public String deleteEmployee(Integer eid);
	
	public List<Employee> getAllEmployee();
	

}
