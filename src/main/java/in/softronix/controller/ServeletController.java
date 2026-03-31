package in.softronix.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.softronix.entity.Employee;
import in.softronix.factory.ServiceFactory;
import in.softronix.service.EmployeeService;


@WebServlet("/add")
public class ServeletController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//System.out.println("hi");
		String button=request.getParameter("button"); //Register
		
		System.out.println(button);
		
		RequestDispatcher rd=null;
		
		//Dependency injection
		
		EmployeeService service=ServiceFactory.getService();
		Employee emp=new Employee();
		
		if(button.equals("Register"))
		{
			emp.setEid(Integer.parseInt(request.getParameter("eid")));
			
			emp.setEname(request.getParameter("ename"));
			
			emp.setEsal(Float.parseFloat(request.getParameter("esal")));
			
			emp.setGender(request.getParameter("gender"));
			
			emp.setEaddr(request.getParameter("eaddr"));
			
			String status = service.insertEmployee(emp);
			
			if(status.equals("success"))
			{
				rd=request.getRequestDispatcher("/register.jsp");
				
         		rd.forward(request, response);
			}
		}
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
 
		
		
		
		RequestDispatcher rd=null;
		
		//Dependency injection
		
		EmployeeService service=ServiceFactory.getService();
		

		
		
			List<Employee> employee = service.getAllEmployee();
			
			if(employee !=null)
			{
				request.setAttribute("employee", employee);
				rd=request.getRequestDispatcher("/show.jsp");
				rd.forward(request, response);
			}
		
		
		
	}

}
