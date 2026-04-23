package com.farmloan;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/loantracker")
public class Loantracker extends HttpServlet{

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String farmerName = request.getParameter("farmerName");
	        String number = request.getParameter("number");
	        String amount = request.getParameter("amount");
	        String lender = request.getParameter("lender");
	        String category = request.getParameter("category");

	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/farmer", "root", "root");

	            String query = "INSERT INTO loans (farmerName, number, amount, lender, category) VALUES (?, ?, ?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, farmerName);
	            ps.setString(2, number);
	            ps.setString(3, amount);
	            ps.setString(4, lender);
	            ps.setString(5, category);

	            int i = ps.executeUpdate();

	            if (i > 0) {
	                out.println("<h3>Loan Submitted Successfully!</h3>");
	            } else {
	                out.println("<h3>Loan Submission Failed. Please try again.</h3>");
	            }
	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("<h3>Error: " + e.getMessage() + "</h3>");
	        }
	    }
}
