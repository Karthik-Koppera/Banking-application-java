package com.banking;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class Display
 */
@WebServlet("/Display")
public class Display extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		PrintWriter out  = response.getWriter();
		response.setContentType("text/html");
		
		HttpSession session = request.getSession(false);
		
		String accountNumber = request.getParameter("accountNumber");
		Connection con = null;
		if(session!=null)
		{
			String username = (String) session.getAttribute("user");
			 out.println("<h1 style='text-align:center'>Welcome, " + username + " Continue with your transactions</h1>");
		try
		{
		 con = DBConnection.get();
			
		String sql = "SELECT balance FROM account WHERE num=?";
		
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1,accountNumber);
		
		ResultSet rs = ps.executeQuery();
		
		if(!rs.next())
		{
			out.println("<h3 style='text-align:center'>Failed To Display Account Balance - Try Again!</h3>");
			RequestDispatcher rd = request.getRequestDispatcher("./user.html");
			rd.include(request,response);
			return;
		}
		
		// Display Balance
		out.println("<h2 style='text-align:center'>Balance:" +rs.getDouble(1)+"</h2>");
		RequestDispatcher rd = request.getRequestDispatcher("./user.html");
		rd.include(request,response);
		
		}
		catch(Exception e)
		{
			try {
                if (con != null)
                		con.close();
            } catch (Exception ex) {
            		e.printStackTrace();
            }

            out.println("<h3 style='text-align:center;color:red;'>Transaction Failed! Try Again.</h3>");
            request.getRequestDispatcher("user.html").include(request, response);
		}
		}
	}

}
