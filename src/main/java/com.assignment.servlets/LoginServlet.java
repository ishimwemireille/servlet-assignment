package com.assignment.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Login Result</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f4f6f8; "
                + "display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");
        out.println(".box { background: white; padding: 30px; width: 400px; "
                + "border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); text-align: center; }");
        out.println(".success { color: #28a745; font-size: 22px; }");
        out.println(".error { color: #dc3545; font-size: 20px; }");
        out.println("a { display: inline-block; margin-top: 20px; text-decoration: none; "
                + "color: white; background: #007bff; padding: 10px 15px; border-radius: 4px; }");
        out.println("a:hover { background: #0056b3; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='box'>");

        if (password.length() < 8) {
            out.println("<p class='error'>Hello " + username
                    + ", your password is weak. Try a stronger one.</p>");
        } else {
            out.println("<p class='success'>Welcome " + username + "</p>");
        }

        out.println("<a href='index.jsp'>Back to Login</a>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
