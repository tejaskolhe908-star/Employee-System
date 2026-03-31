package in.softronix.factory;

import in.softronix.service.EmployeeService;
import in.softronix.service.EmployeeServiceImpl;

public class ServiceFactory {
	
	private static EmployeeService service=null;
	
	static
	{
		service=new EmployeeServiceImpl();
	}
	
	public static EmployeeService getService()
	{
		return service;
	}

}
