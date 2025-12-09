package com.banking;

import java.io.*;
import java.sql.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Update")
public class Update extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    PrintWriter out  = response.getWriter();
	    response.setContentType("text/html");
	    HttpSession session  = request.getSession(false);

	    if(session == null || session.getAttribute("user") == null) {
	        response.sendRedirect("login.html");
	        return;
	    }

	    String accountNumber = request.getParameter("accountNumber");
	    String username = (String) session.getAttribute("user");
	    out.println("<h1 style='text-align:center'>Welcome, " + username + " Continue with your transactions</h1>");

	    try (Connection con = DBConnection.get();
	         PreparedStatement ps = con.prepareStatement("SELECT * FROM account WHERE num=?")) {

	        ps.setString(1, accountNumber);
	        ResultSet rs = ps.executeQuery();

	        if(!rs.next()) {
	            out.println("<h3 style='text-align:center'>No account found!</h3>");
	            request.getRequestDispatcher("user.html").include(request, response);
	            return;
	        }

	        // Show the update form with pre-filled name
	        out.println("<style>");
	   out.println("form");
	   out.println("{");
	   out.println("border:1px solid black;");
	   out.println("width:100%;");
	   out.println("max-width:300px;");
	   out.println("margin:20px auto;");
	   out.println("padding:5px;");
	   out.println("}");
	   out.println("form h2");
	   out.println("{");
	   out.println("text-align:center;");
	   out.println("margin-bottom:8px;");
	   out.println("}");
	    	
	    	out.println("input[type='text'],input[type='submit']");
	    			out.println("{");
	    		out.println("margin:4px 0px;");
	    		out.println("width:100%;");
	    		out.println("padding:2px 5px;");
	    		out.println("}");	
	    	
	        out.println("</style>");
	        out.println("<form action='Update' method='post'>");
	        out.println("Account Number: <input type='text' name='accountNumber' value='" + rs.getString(1) + "' readonly><br/>");
	        out.println("Name: <input type='text' name='accountName' value='" + rs.getString(2) + "' required autofocus><br/>");
	        out.println("<input type='submit' value='Update Name'>");
	        out.println("</form>");

	    } catch(Exception e) {
	        out.println("<h3 style='text-align:center'>Error fetching account!</h3>");
	        request.getRequestDispatcher("user.html").include(request, response);
	    }
	}


	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		PrintWriter out  = response.getWriter();
		response.setContentType("text/html");
		HttpSession session  = request.getSession(false);
		
		String accountNumber = request.getParameter("accountNumber");
		String accountName = request.getParameter("accountName");
		
		if(session!=null)
		{
			String username = (String) session.getAttribute("user");
			 out.println("<h1 style='text-align:center'>Welcome, " + username + " Continue with your transactions</h1>");
		try
		{
		Connection con = DBConnection.get();
			
		String sql = "UPDATE account SET name=? WHERE num=?";
		
		PreparedStatement ps = con.prepareStatement(sql);
		
		
		ps.setString(1,accountName);
		ps.setString(2,accountNumber);
		
		int count = ps.executeUpdate();
		
		if(count>0)
		{
			
			// Update name
			out.println("<h3 style='text-align:center'>Updated Name Successfully!</h3>");
			RequestDispatcher rd = request.getRequestDispatcher("./user.html");
			rd.include(request,response);
		}
		else {
		out.println("<h3 style='text-align:center'>Failed To Update No account Found - Try Again!</h3>");
		RequestDispatcher rd = request.getRequestDispatcher("./user.html");
		rd.include(request,response);
		return;
		}
	}
		catch(Exception e)
		{
			out.println("<h3 style='text-align:center'>Failed To Update No account Found - Try Again!</h3>");
			request.getRequestDispatcher("user.html").include(request, response);
		}
	}

	}

}
