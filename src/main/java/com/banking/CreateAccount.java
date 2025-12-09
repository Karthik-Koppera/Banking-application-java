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


@WebServlet("/CreateAccount")
public class CreateAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		HttpSession session = request.getSession(false);
		
		String accountNumber = request.getParameter("accountNumber").trim();
		String accountName = request.getParameter("accountName").trim();
		double balance = Double.parseDouble(request.getParameter("balance"));
		
		if(session!=null)
		{
			String user = (String) session.getAttribute("user");
			out.println("<h1 style='text-align:center'>Welcome, " + user + " Continue with your transactions</h1>");
		try
		{
			Connection con = DBConnection.get();
			
			String sql = "INSERT INTO account VALUES(?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1,accountNumber);
			ps.setString(2,accountName);
			ps.setDouble(3,balance);
			
			int count = ps.executeUpdate();
			
			if(count > 0)
			{
				out.println("<h3 style='text-align:center'>Account Created Sucessfully!</h3>");
				 RequestDispatcher rd = request.getRequestDispatcher("./user.html");
				 rd.include(request, response);
			}
			else
			{
				out.println("<h3 style='text-align:center'>Record Already existed - Try Again!</h3>");
				 RequestDispatcher rd = request.getRequestDispatcher("./user.html");
				 rd.include(request, response);
			}
		}
		catch(Exception e)
		{
			out.println("<h3 style='text-align:center'>Record Already existed - Try Again!</h3>");
			 RequestDispatcher rd = request.getRequestDispatcher("./user.html");
			 rd.include(request, response);
		}
	}
	}

}
