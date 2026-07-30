package com.controller;
import java.io.IOException;
import com.dao.AdminDAO;
import com.model.Admin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/adminRegister")
public class AdminRegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String cpassword = request.getParameter("cpassword");

        if (password == null || cpassword == null || !password.equals(cpassword)) {
            request.setAttribute("errorMsg", "Password and Confirm Password do not match.");
            request.getRequestDispatcher("adminRegister.jsp").forward(request, response);
            return;
        }

        AdminDAO dao = new AdminDAO();

        if (dao.isAdminUsernameTaken(username)) {
            request.setAttribute("errorMsg", "Admin username already exists.");
            request.getRequestDispatcher("adminRegister.jsp").forward(request, response);
            return;
        }

        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(password);

        boolean status = dao.registerAdmin(admin);
        if (status) {
            response.sendRedirect("adminLogin.jsp");
        } else {
            response.sendRedirect("error.jsp");
        }
    }
}
