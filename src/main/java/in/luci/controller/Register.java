package in.luci.controller;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import in.luci.dbconnect.DBconnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/regform")
public class Register extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
    	PrintWriter out = resp.getWriter();
    	resp.setContentType("text/html");
        
        // Step 1: Get form parameters
    	
        String name = req.getParameter("name1");
        String email = req.getParameter("email1");
        String password = req.getParameter("password1");
        String city = req.getParameter("city1");
        
        // Step 2: Insert into DB
        
        try {
            Connection conn = DBconnection.getconnection(); 
            if (conn == null) {
                System.out.println("❌ Connection from DBconnection is null in Register servlet.");
                resp.getWriter().write("❌ Cannot connect to database. Please try again later.");
                return;
            }
            PreparedStatement ps = conn.prepareStatement("INSERT INTO register (name, email, password, city) VALUES (?, ?, ?, ?)");

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, city);

            int count = ps.executeUpdate();

            if (count > 0) {  
            	
                out.println("<h3 style='color:green'> Registration successful! </h3>");
                RequestDispatcher rd = req.getRequestDispatcher("/login.html");
                rd.include(req,resp);
                
            } else {
            	
                out.println("<h3 style='color:red'> Failed to register user </h3>");               
                RequestDispatcher rd = req.getRequestDispatcher("/register.html");
                rd.include(req,resp);
                
            }

            ps.close();
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().write("Error occurred: " + e.getMessage());
        }
    }
}
