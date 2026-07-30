package com.controller;
import java.io.IOException;
import com.dao.RegisterDAO;
import com.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String fname = request.getParameter("fname");
		String lname = request.getParameter("lname");
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String cpassword = request.getParameter("cpassword");

		// Password and Confirm Password must match before we even touch the DB
		if (password == null || cpassword == null || !password.equals(cpassword)) {
			request.setAttribute("errorMsg", "Password and Confirm Password do not match.");
			request.getRequestDispatcher("register.jsp").forward(request, response);
			return;
		}

		RegisterDAO dao = new RegisterDAO();

		if (dao.isUsernameTaken(username)) {
			request.setAttribute("errorMsg", "Username already exists. Please choose another.");
			request.getRequestDispatcher("register.jsp").forward(request, response);
			return;
		}

		User user = new User();
		user.setFname(fname);
		user.setLname(lname);
		user.setUsername(username);
		user.setPassword(password);

		boolean status = dao.registerUser(user);
		if (status) {
			response.sendRedirect("index.jsp");
		} else {
			response.sendRedirect("error.jsp");
		}
	}
}
