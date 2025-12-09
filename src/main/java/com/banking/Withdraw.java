package com.banking;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.*;
import java.sql.*;
import java.io.*;

@WebServlet("/Withdraw")
public class Withdraw extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null) {
            out.println("<h3 style='text-align:center'>Session expired! Please login again.</h3>");
            request.getRequestDispatcher("login.html").include(request, response);
            return;
        }

        String accountNumber = request.getParameter("accountNumber").trim();
        double withdrawAmount = Double.parseDouble(request.getParameter("Withdraw"));

        String username = (String) session.getAttribute("user");
        out.println("<h1 style='text-align:center'>Welcome, " + username + "</h1>");

        Connection con = null;

        try {
            con = DBConnection.get();
            
            con.setAutoCommit(false); // Start transaction

            // Step 1: Check balance
            String sql = "SELECT balance FROM account WHERE num=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            //step-1: Check Balance
            if (!rs.next())
            {
                out.println("<h3 style='text-align:center'>Invalid Account Number!</h3>");
                request.getRequestDispatcher("user.html").include(request, response);
                return;
            }

            double balance = rs.getDouble("balance");

            // Step 2: Check sufficient balance
            if (withdrawAmount > balance) {
                out.println("<h3 style='text-align:center;color:red;'>Insufficient Balance!</h3>");
                request.getRequestDispatcher("user.html").include(request, response);
                return;
            }

            // Step 3: Update balance
            String sql2 = "UPDATE account SET balance = balance - ? WHERE num=?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setDouble(1, withdrawAmount);
            ps2.setString(2, accountNumber);

            ps2.executeUpdate();

            con.commit();  // SUCCESS

            out.println("<h3 style='text-align:center;color:green;'>Amount Withdrawn Successfully!</h3>");
            request.getRequestDispatcher("user.html").include(request, response);

        } catch (Exception e) {

            try {
                if (con != null)
                    con.rollback();  // ROLLBACK on error
            } catch (Exception ex) {
            		e.printStackTrace();
            }

            out.println("<h3 style='text-align:center;color:red;'>Transaction Failed! Try Again.</h3>");
            request.getRequestDispatcher("user.html").include(request, response);

        }
    }
}
