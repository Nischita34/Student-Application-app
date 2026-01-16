package in.ps.Studentapp.Servlet;

import java.io.IOException;
import java.util.ArrayList;

import in.ps.Studentapp.dao.*;
import in.ps.Studentapp.dto.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/student")
public class StudentDashboard extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        req.getRequestDispatcher("student-dashboard.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Student s = (Student) session.getAttribute("student");
        String action = req.getParameter("action");

        StudentDAOImp sdao = new StudentDAOImp();
        CoursesDAOImpl cdao = new CoursesDAOImpl();
        PaymentDAOImpl pdao = new PaymentDAOImpl();

        if (action == null) {
            req.getRequestDispatcher("student-dashboard.jsp").forward(req, resp);
            return;
        }

        switch (action) {

 
        case "viewCourses":
            ArrayList<Payment> payList = pdao.getPaymentbyStudentId(s.getId());

            if (payList == null || payList.isEmpty()) {
                req.setAttribute("msg", "No purchased courses found!");
                req.getRequestDispatcher("student-dashboard.jsp").forward(req, resp);
                return;
            }

            ArrayList<Courses> purchasedCourses = new ArrayList<>();

            for (Payment p : payList) {
                Courses c = cdao.getCourses(p.getCourseId());
                purchasedCourses.add(c);
            }

            req.setAttribute("courseList", purchasedCourses);
            req.setAttribute("paymentList", payList);
            req.getRequestDispatcher("view-student-courses.jsp").forward(req, resp);
            break;

   
        case "buyCoursePage":
            ArrayList<Courses> allCourses = cdao.getCourses();
            req.setAttribute("courses", allCourses);
            req.getRequestDispatcher("buy-course.jsp").forward(req, resp);
            break;

     
        case "buyCourse":
            int cid = Integer.parseInt(req.getParameter("courseId"));

            Payment pay = new Payment();
            pay.setCourseId(cid);
            pay.setStudentId(s.getId());
            pay.setMethod(req.getParameter("method"));
            pay.setStatus("pending");
            pay.setPath("NA");

            boolean ok = pdao.insertPayment(pay);

            req.setAttribute("msg", ok ?
                    "Payment request submitted. Admin will approve!"
                    : "Payment failed!");

            req.getRequestDispatcher("student-dashboard.jsp").forward(req, resp);
            break;

    
        case "viewProfile":
            req.setAttribute("profile", s);
            req.getRequestDispatcher("view-profile.jsp").forward(req, resp);
            break;

        case "updateAccountPage":
            req.setAttribute("profile", s);
            req.getRequestDispatcher("update-student.jsp").forward(req, resp);
            break;

        case "updateAccount":
            s.setName(req.getParameter("name"));
            s.setEmail(req.getParameter("email"));
            s.setPassword(req.getParameter("password"));

            boolean updated = sdao.updateStudent(s);

            req.setAttribute("msg", updated ?
                    "Account updated successfully!" :
                    "Failed to update account!");

            req.getRequestDispatcher("student-dashboard.jsp").forward(req, resp);
            break;

      
        case "viewPayments":
            ArrayList<Payment> payments = pdao.getPaymentbyStudentId(s.getId());
            req.setAttribute("payments", payments);
            req.getRequestDispatcher("view-student-payments.jsp").forward(req, resp);
            break;

        default:
            req.getRequestDispatcher("student-dashboard.jsp").forward(req, resp);
        }
    }
}
