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
@WebServlet("/login")
public class login extends HttpServlet{

	private static final long serialVersionUID = 1L;
	  protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

		  response.setContentType("text/html");
		  PrintWriter out = response.getWriter();
		  String username = request.getParameter("username");
	        String password = request.getParameter("password");


			try
			{
	        Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/farmer", "root", "root");

			String query = "SELECT * FROM register WHERE fullName = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            var rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h3>Login Successful!</h3>");
            } else {
                out.println("<h3>Login Failed. Invalid credentials.</h3>");
            }
			  rs.close();
			  ps.close();
			  con.close();

	        } catch (Exception e) {
	            out.println("<h3>Error: " + e.getMessage() + "</h3>");
	            e.printStackTrace();
			}
	  }
}
    
			
			
	  
	  

	
		
