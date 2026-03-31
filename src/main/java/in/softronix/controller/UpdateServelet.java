package in.softronix.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.softronix.entity.Employee;
import in.softronix.factory.ServiceFactory;
import in.softronix.service.EmployeeService;


@WebServlet("/edit/*")
public class UpdateServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		

		String param = request.getPathInfo();
		
//		RequestDispatcher rd=null;
		
		EmployeeService service = ServiceFactory.getService();	
		
		if(param==null || param.equals("/") || !param.substring(1).matches("\\d+"))
		{
			response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Invalid student ID");
			return;
		}
		
		int eid= Integer.parseInt(param.substring(1));
		System.out.println("Student ID: "+eid);
		
		Employee employee = service.searchEmployee(eid);
		
		RequestDispatcher rd=null;
		
		if(employee !=null)
		{
			request.setAttribute("employee", employee);
			rd=request.getRequestDispatcher("/edit.jsp");
			rd.forward(request, response);
		}
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
              EmployeeService service = ServiceFactory.getService();
              
              Employee emp=new Employee();
      		
      		
      			emp.setEid(Integer.parseInt(request.getParameter("eid")));
      			
      			emp.setEname(request.getParameter("ename"));
      			
      			emp.setEsal(Float.parseFloat(request.getParameter("esal")));
      			
      			emp.setGender(request.getParameter("gender"));
      			
      			emp.setEaddr(request.getParameter("eaddr"));
      			
      			String status = service.updateEmployee(emp);
      			
      			RequestDispatcher rd=null;
      			
      			if("success".equals("success"))
      			{
      				response.sendRedirect(request.getContextPath()+"/add");
      				
               		
      			}
      			else
      			{
      				request.setAttribute("error", "Unable to Update Employee");
      				rd=request.getRequestDispatcher("/error.jsp");
      				rd.forward(request, response);
      			}
      		
              
      	}

}
