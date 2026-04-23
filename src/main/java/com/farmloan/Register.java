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


@WebServlet("/register")
public class Register extends HttpServlet {
	
	@Override
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

		String fullName = request.getParameter("fullname");
		String aadharNumber = request.getParameter("aadhar");
		String email = request.getParameter("email");
		String phoneNumber = request.getParameter("phone");
		String password = request.getParameter("password");
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/farmer", "root", "root");

					String query = "INSERT INTO register (fullName, aadharnumber, email, phoneNumber, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            
            ps.setString(1, fullName);
            ps.setString(2, aadharNumber);
            ps.setString(3, email);
            ps.setString(4, phoneNumber);
            ps.setString(5, password);

            int i = ps.executeUpdate();


            if (i > 0) {
                out.println("<h3>Registration Successful!</h3>");
            } else {
                out.println("<h3>Registration Failed. Please try again.</h3>");
            }
            ps.close();
            con.close();

		}
		catch(Exception e)
		{
			e.printStackTrace();
			out.println("<h3>Error: " + e.getMessage() + "</h3>");
		}
	}
}	 
				


