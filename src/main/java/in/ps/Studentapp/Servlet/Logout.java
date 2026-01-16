package in.ps.Studentapp.Servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import in.ps.Studentapp.dto.Student;

@WebServlet("/logout")
public class Logout extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session != null) {

            String emailEntered = req.getParameter("email");
            Student student = (Student) session.getAttribute("student"); // retrieve student object
            String sessionEmail = (student != null) ? student.getEmail() : null; // get student's email

            if(emailEntered != null && sessionEmail != null && emailEntered.equals(sessionEmail)) {

                session.invalidate();
                resp.sendRedirect(req.getContextPath() + "/login.jsp");

            } else {
                req.setAttribute("error", "Email does not match! Logout failed.");
                req.getRequestDispatcher("logout.jsp").forward(req, resp);
            }

        } else {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
        }
    }
}
