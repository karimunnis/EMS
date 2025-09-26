package com.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.EmployeeDAO;
import com.dao.MedicineDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        HttpSession session = request.getSession(true);

        // ✅ Admin login (hardcoded for simplicity)
        if (email.equals("admin@cg.com") && password.equals("admin@cg")) {
//            session.setAttribute("role", admin);
            session.setAttribute("email", email);
            response.sendRedirect("admindashboard.jsp");
        } else {
            // ✅ Check in DB using UserDAO
            EmployeeDAO dao = new MedicineDAO();
            try {
                boolean status = dao.checkUser(email, password);
                if (status) {
                    session.setAttribute("role", "user");
                    session.setAttribute("email", email);
                    response.sendRedirect("dashboard.jsp");
                } else {
                    // Invalid login
                    RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
                    request.setAttribute("status", "Invalid username or password!");
                    dispatcher.forward(request, response);
                }
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
                throw new ServletException("Login error", e);
            }
        }
    }
}