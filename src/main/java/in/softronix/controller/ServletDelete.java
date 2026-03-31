package in.softronix.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.softronix.factory.ServiceFactory;
import in.softronix.service.EmployeeService;


@WebServlet("/delete/*")
public class ServletDelete extends HttpServlet {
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
		
		String status=service.deleteEmployee(eid);
		
		if("delete".equals(status))
		{
			response.sendRedirect(request.getContextPath() + "/add");
		}
		else
		{
			request.setAttribute("error", "Unable to delete employee");
			RequestDispatcher rd=request.getRequestDispatcher("/error.jsp");
			rd.forward(request,response);
		}
		
		
		System.out.println(param);
		System.out.println(param.substring(0));
		System.out.println(param.substring(1));
		
		
		
		
		String deleteEmployee = service.deleteEmployee(eid);
		
//		if(deleteEmployee.equals("delete"))
//		{
//			request.getRequestDispatcher("/show.jsp");
//			rd.forward(request,response);
//		}
		
	}

}