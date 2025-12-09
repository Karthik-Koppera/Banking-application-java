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


@WebServlet("/Deposit")
public class Deposit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		 PrintWriter out = response.getWriter();
		 response.setContentType("text/html");
		 HttpSession session = request.getSession(false);
		 
		 String accoutNumber = request.getParameter("accountNumber");
		 Double amountDeposit = Double.parseDouble(request.getParameter("deposit"));
		 
		 if(session!=null)
		 {
			 String username = (String) session.getAttribute("user");
			 out.println("<h1 style='text-align:center'>Welcome, " + username + " Continue with your transactions</h1>");
			 
			 try
			 {
				 Connection con = DBConnection.get();
				 
				 String sql = "UPDATE account SET balance=balance+? WHERE num = ?";
				 
				 PreparedStatement ps = con.prepareStatement(sql);
				 
				 ps.setDouble(1,amountDeposit);
				 ps.setString(2,accoutNumber);
				 
				int count = ps.executeUpdate();
				
				if(count > 0)
				{
					out.println("<h3 style='text-align:center'>Amount Deposited Sucessfully!</h3>");
					RequestDispatcher rd = request.getRequestDispatcher("./user.html");
					rd.include(request,response);
				}
				else
				{
					out.println("<h3 style='text-align:center'>Failed to Deposit Amount - Invalid Account Number - Try Again</h3>");
					RequestDispatcher rd = request.getRequestDispatcher("./user.html");
					rd.include(request,response);
				}
			 }
			 catch(Exception e)
			 {
				 	out.println("<h3 style='text-align:center'>Failed to Deposit Amount - Invalid Account Number - Try Again</h3>");
					RequestDispatcher rd = request.getRequestDispatcher("./user.html");
					rd.include(request,response);
			 }

		 }
	}

}
