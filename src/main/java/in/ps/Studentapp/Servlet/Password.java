package in.ps.Studentapp.Servlet;

import java.io.IOException;

import in.ps.Studentapp.dao.StudentDAO;
import in.ps.Studentapp.dao.StudentDAOImp;
import in.ps.Studentapp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/resetPassword")

public class Password extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
		Student s = new Student();
		StudentDAO sdao = new StudentDAOImp();
		 s.setEmail(req.getParameter("mail"));
		 s.setPhone(Long.parseLong(req.getParameter("phone")));
		 if(req.getParameter("password").equals(req.getParameter("confirm password"))) {
			 s.setPassword(req.getParameter("password"));
			 boolean result = sdao.insertStudent(s);
			 if(result) {
				 req.setAttribute("message","password is correct");
				 RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
				 rd.forward(req, resp);
			 }
			 else {
				 req.setAttribute("message","password is incorrect");
				 RequestDispatcher rd = req.getRequestDispatcher("password.jsp");
				 rd.forward(req, resp);
			 }
		 }
	}

}
