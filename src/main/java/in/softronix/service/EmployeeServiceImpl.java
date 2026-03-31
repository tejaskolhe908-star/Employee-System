package in.softronix.service;

import java.util.List;

import in.softronix.dao.EmployeeDao;
import in.softronix.entity.Employee;
import in.softronix.factory.DaoFactory;

public class EmployeeServiceImpl implements EmployeeService {
	
	EmployeeDao dao=DaoFactory.getDao();
	String status="";

	@Override
	public String insertEmployee(Employee employee) {
		
		status=dao.insert(employee);
		
		return status;
	}

	@Override
	public Employee searchEmployee(Integer eid) {
		
		Employee employee = dao.search(eid);
	
		return employee;
	}

	@Override
	public String updateEmployee(Employee employee) {
		
		String emp = dao.update(employee);
		
		return emp;
	}

	@Override
	public String deleteEmployee(Integer eid) {
		
		String status = dao.delete(eid);
		return status;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> emp = dao.getAllEmp();
		return emp;
	}

}
