package in.softronix.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.softronix.entity.Employee;
import in.softronix.factory.ConnectionFactory;

public class EmployeeDaoImpl implements EmployeeDao {
	
	Connection con=ConnectionFactory.getConnetConnection();
	
	String status="";

	@Override
	public String insert(Employee e) {
		
		try
		{
			String sql="insert into employee values(?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, e.getEid());
			ps.setString(2, e.getEname());
			ps.setFloat(3, e.getEsal());
			ps.setString(4, e.getGender());
			ps.setString(5, e.getEaddr());
			
			ps.execute();
			
			status="success";
			
			
		}
		catch(SQLException e1)
		{
			status="failure";
			e1.printStackTrace();
		}
		
		return status;
	}

	@Override
	public Employee search(Integer eid) {
		
		Employee emp=new Employee();
		
		String sql="select * from employee where eid=?";
		try {
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, eid);
			
			ResultSet rs = ps.executeQuery();
			
			
			
			while(rs.next())
			{
				emp.setEid(rs.getInt("eid"));
				emp.setEname(rs.getString("ename"));
				emp.setEsal(rs.getFloat("esal"));
				emp.setGender(rs.getString("gender"));
				emp.setEaddr(rs.getString("eaddr"));
			}
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return emp;
	}

	@Override
	public String update(Employee e) {
		
		try
		{
			String sql="update employee set ename=?, esal=?, gender=?, eaddr=? where eid=?";
			PreparedStatement ps=con.prepareStatement(sql);
			
			
			ps.setString(1, e.getEname());
			ps.setFloat(2, e.getEsal());
			ps.setString(3, e.getGender());
			ps.setString(4, e.getEaddr());
			ps.setInt(5, e.getEid());
			
			ps.execute();
			
			status="success";
			
			
		}
		catch(SQLException e1)
		{
			status="failure";
			e1.printStackTrace();
		}
		
		return status;
		
		
	}

	@Override
	public String delete(Integer eid) {
		
		try {
			String sql="delete from employee where eid=?";

			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, eid);
			
			ps.executeUpdate();
			
			status="delete";
			
		} catch (SQLException e) {
			status="failure";
			e.printStackTrace();
		}
		
		return status;
	}

	@Override
	public List<Employee> getAllEmp() {
		
		String sql="select * from employee";
		
		List<Employee> emp=new ArrayList<>();
		
		
		
		PreparedStatement ps;
		try {
			ps=con.prepareStatement(sql);
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next())
			{
				
				Employee e=new Employee();
				e.setEid(Integer.parseInt(rs.getString("eid")));
				e.setEname(rs.getString("ename"));
				e.setEsal(Float.parseFloat(rs.getString("esal")));
				e.setGender(rs.getString("gender"));
				e.setEaddr(rs.getString("eaddr"));
				
				emp.add(e);
			}
			
		} catch (SQLException e1) {
			
			e1.printStackTrace();
		}
		return emp;
	}

}
