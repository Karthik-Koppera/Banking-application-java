package com.banking;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		PrintWriter out = response.getWriter();
		 response.setContentType("text/html");
		 
		 String username = request.getParameter("uname").trim();
		 String password = request.getParameter("pwd").trim();
		 
		 try
		 {
			    Connection con = DBConnection.get();
				
				String sql = "SELECT password FROM register WHERE username=?";
				
				PreparedStatement ps = con.prepareStatement(sql);
				
				ps.setString(1, username);
				
				ResultSet rs = ps.executeQuery();
				
				if(rs.next())
				{
					if(password.equals(rs.getString(1)))
					{
						 HttpSession session = request.getSession();
						 
						 session.setAttribute("user", username);
						 
						 out.println("<h3 style='text-align:center;margin:20px'>Welcome " +username+ "</h3>");
						 RequestDispatcher rd = request.getRequestDispatcher("/user.html");
						 rd.include(request, response);
					}
					else
					{
						out.println("<h3 style='text-align:center'>Invalid User name and Password - Try Again</h3>");
						RequestDispatcher rd = request.getRequestDispatcher("/login.html");
						rd.include(request, response);
					}
				}
				else
				{
					out.println("<h3 style='text-align:center'>Invalid User - Try Again</h3>");
					RequestDispatcher rd = request.getRequestDispatcher("/login.html");
					rd.include(request, response);
				}
		 }
		 catch(SQLException e)
		 {
			 out.println("<h3 style='text-align:center'>Database Error: "+e.getMessage()+"</h3>");
			 RequestDispatcher rd = request.getRequestDispatcher("/login.html");
				rd.include(request, response);
		 }
	}

}
