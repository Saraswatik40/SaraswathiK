package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/l")
public class LoginServlet extends HttpServlet{
protected void doPost(HttpServletRequest arg0, HttpServletResponse arg1 ) throws IOException {
	String s1=arg0.getParameter("username");
	String s2=arg0.getParameter("password");
	if(s1.equals("admin") && s2.equals("1234")) {
		arg1.getWriter().print("Login Successful");
	}else {
		arg1.getWriter().print("Invalid password or Username");
	}
}
}
