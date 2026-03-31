package in.softronix.factory;

import in.softronix.dao.EmployeeDao;
import in.softronix.dao.EmployeeDaoImpl;

public class DaoFactory {
	
	private static EmployeeDao dao=null;
	
	static
	{
		dao=new EmployeeDaoImpl();
	}
	
	public static EmployeeDao getDao()
	{
		return dao;
	}

}
