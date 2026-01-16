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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        StudentDAO sdao = new StudentDAOImp();
        Student s = sdao.getStudent(req.getParameter("mail"), req.getParameter("password"));

        if (s != null) {

            HttpSession session = req.getSession();
            session.setAttribute("student", s);
            session.setAttribute("email", s.getEmail());

            if (s.getId() == 1) {
             
                resp.sendRedirect(req.getContextPath() + "/admin");
            } else {
             
                resp.sendRedirect(req.getContextPath() + "/student");
            }

        } else {
            req.setAttribute("error", "Failed to login. Invalid email or password.");
            RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
            rd.forward(req, resp);
        }
    }
}
