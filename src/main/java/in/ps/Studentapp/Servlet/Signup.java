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

@WebServlet("/signup")
public class Signup extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        Student s = new Student();
        StudentDAO sdao = new StudentDAOImp();

       
        s.setName(req.getParameter("name"));
        s.setPhone(Long.parseLong(req.getParameter("phone")));
        s.setEmail(req.getParameter("mail")); // Correct ↓ using name="mail"

        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

    
        if (password.equals(confirmPassword)) {

            s.setPassword(password);

            boolean result = sdao.insertStudent(s);

            if (result) {
                req.setAttribute("success", "Signup successful! Please login.");
                RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
                rd.forward(req, resp);
            } else {
                req.setAttribute("error", "Signup failed! Try again.");
                RequestDispatcher rd = req.getRequestDispatcher("signup.jsp");
                rd.forward(req, resp);
            }

        } else {
            req.setAttribute("error", "Passwords do not match.");
            RequestDispatcher rd = req.getRequestDispatcher("signup.jsp");
            rd.forward(req, resp);
        }
    }
}
