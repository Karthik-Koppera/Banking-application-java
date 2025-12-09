package com.banking;

import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Transfer")
public class Transfer extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");

        HttpSession session = request.getSession(false);

        String accountNumber1 = request.getParameter("accountNumber1").trim();
        double transferAmount = Double.parseDouble(request.getParameter("amount"));

        if(session != null) {

            String username = (String) session.getAttribute("user");
            out.println("<h1 style='text-align:center'>Welcome, " + username + "</h1>");

            try (Connection con = DBConnection.get()) {

                String sql1 = "SELECT balance FROM account WHERE num=?";
                PreparedStatement ps1 = con.prepareStatement(sql1);
                ps1.setString(1, accountNumber1);
                ResultSet rs = ps1.executeQuery();

                if(!rs.next()) {
                    out.println("<h3>Account Number does not Exist - Try Again!</h3>");
                    request.getRequestDispatcher("user.html").include(request, response);
                    return;
                }

                if(transferAmount > rs.getDouble("balance")) {
                    out.println("<h3>Insufficient Balance - Try Again!</h3>");
                    request.getRequestDispatcher("user.html").include(request, response);
                    return;
                }

                // Display Transfer Form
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
                out.println("<form action='Transfer' method='post' style='border:1px solid black; padding:10px; width:300px; margin:auto;'>");
                out.println("<h2>Transfer Money</h2>");
                out.println("Source Account: <input type='text' name='accountNumber1' value='" + accountNumber1 + "' readonly><br/>");
                out.println("Amount: <input type='text' name='amountTransfer' required><br/>");
                out.println("Destination Account: <input type='text' name='accountNumber2' required><br/>");
                out.println("<input type='submit' value='Transfer'>");
                out.println("</form>");

            } catch (Exception e) {
                out.println("<h3>Error occurred!</h3>");
                request.getRequestDispatcher("user.html").include(request, response);
            }
        }
    }



    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        HttpSession session = request.getSession(false);

        // Correct parameters
        String accountNumber1 = request.getParameter("accountNumber1").trim();
        double transferAmount = Double.parseDouble(request.getParameter("amountTransfer"));
        String accountNumber2 = request.getParameter("accountNumber2").trim();

        if(session != null) {
            String username = (String) session.getAttribute("user");
            out.println("<h1 style='text-align:center'>Welcome, " + username + "</h1>");

            try (Connection con = DBConnection.get()) {

                con.setAutoCommit(false); // Start transaction

                // Debit source account
                PreparedStatement ps1 = con.prepareStatement("UPDATE account SET balance = balance - ? WHERE num=?");
                ps1.setDouble(1, transferAmount);
                ps1.setString(2, accountNumber1);
                int debit = ps1.executeUpdate();

                if(debit == 0) {
                    out.println("<h3>Source Account Not Found!</h3>");
                    con.rollback();
                    request.getRequestDispatcher("user.html").include(request, response);
                    return;
                }

                // Credit destination account
                PreparedStatement ps2 = con.prepareStatement("UPDATE account SET balance = balance + ? WHERE num=?");
                ps2.setDouble(1, transferAmount);
                ps2.setString(2, accountNumber2);
                int credit = ps2.executeUpdate();

                if(credit == 0) {
                    out.println("<h3>Destination Account Not Found!</h3>");
                    con.rollback();
                    request.getRequestDispatcher("user.html").include(request, response);
                    return;
                }

                // If both success
                con.commit();
                out.println("<h3 style='text-align:center'>Amount Successfully Transferred!</h3>");
                request.getRequestDispatcher("user.html").include(request, response);

            } catch (Exception e) {
                out.println("<h3>Transfer Failed - Try Again!</h3>");
                request.getRequestDispatcher("user.html").include(request, response);
            }
        }
    }
}
