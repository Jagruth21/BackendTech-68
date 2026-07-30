package com.controller;
import java.io.IOException;
import com.dao.AdminDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        AdminDAO dao = new AdminDAO();
        boolean status = dao.validateAdmin(username, password);
        if (status) {
            HttpSession session = request.getSession();
            session.setAttribute("adminUsername", username);
            response.sendRedirect("adminDashboard.jsp");
        } else {
            request.setAttribute("errorMsg", "Invalid admin username or password.");
            request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
        }
    }
}
