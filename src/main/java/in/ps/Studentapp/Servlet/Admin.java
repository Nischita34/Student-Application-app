package in.ps.Studentapp.Servlet;

import java.io.IOException;
import java.util.ArrayList;

import in.ps.Studentapp.dao.*;
import in.ps.Studentapp.dto.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin")
public class Admin extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Student admin = (Student) session.getAttribute("student");

        if (admin.getId() != 1) {
            resp.sendRedirect("login.jsp");
            return;
        }

        req.getRequestDispatcher("admin.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null || action.isEmpty()) {
            req.getRequestDispatcher("admin.jsp").forward(req, resp);
            return;
        }

        StudentDAO sdao = new StudentDAOImp();
        CoursesDAO cdao = new CoursesDAOImpl();
        PaymentDAO pdao = new PaymentDAOImpl();

        switch (action) {

        case "viewUsers":
            ArrayList<Student> students = sdao.getStudent();
            req.setAttribute("students", students);
            req.getRequestDispatcher("viewuser.jsp").forward(req, resp);
            break;

    
        case "deleteUser":
            int id = Integer.parseInt(req.getParameter("id"));
            boolean uDeleted = sdao.deleteStudent(id);
            req.setAttribute("msg",
                    uDeleted ? "User deleted successfully!" : "User not found!");
            req.getRequestDispatcher("admin.jsp").forward(req, resp);
            break;

        case "addCourse":
            Courses c = new Courses();
            c.setCourseName(req.getParameter("cname"));
            c.setCourseInfo(req.getParameter("cinfo"));
            c.setMonth(Integer.parseInt(req.getParameter("month")));
            c.setFees(Double.parseDouble(req.getParameter("fees")));

            boolean inserted = cdao.insertCourses(c);
            req.setAttribute("msg",
                    inserted ? "Course added successfully!" : "Failed to add course!");
            req.getRequestDispatcher("admin.jsp").forward(req, resp);
            break;

      
        case "updateCourse":
            int cidUpdate = Integer.parseInt(req.getParameter("id"));
            Courses courseUpdate = cdao.getCourses(cidUpdate);

            if (courseUpdate == null) {
                req.setAttribute("msg", "Course not found!");
                req.getRequestDispatcher("admin.jsp").forward(req, resp);
                break;
            }

            courseUpdate.setCourseName(req.getParameter("cname"));
            courseUpdate.setCourseInfo(req.getParameter("cinfo"));
            courseUpdate.setMonth(Integer.parseInt(req.getParameter("month")));
            courseUpdate.setFees(Double.parseDouble(req.getParameter("fees")));

            boolean updated = cdao.updateCourses(courseUpdate);
            req.setAttribute("msg",
                    updated ? "Course updated successfully!" : "Failed to update course!");
            req.getRequestDispatcher("admin.jsp").forward(req, resp);
            break;

     
        case "deleteCourse":
            int cidDelete = Integer.parseInt(req.getParameter("id"));
            boolean cDeleted = cdao.deleteCourses(cidDelete);

            req.setAttribute("msg",
                    cDeleted ? "Course deleted successfully!" : "Course not found!");
            req.getRequestDispatcher("admin.jsp").forward(req, resp);
            break;

     
        case "viewPayments":
            ArrayList<Payment> payments = pdao.getPayment();
            req.setAttribute("payments", payments);
            req.getRequestDispatcher("view-payments.jsp").forward(req, resp);
            break;

       
        case "approvePayment":
            int pid = Integer.parseInt(req.getParameter("pid"));
            Payment pay = pdao.getPayment(pid);

            if (pay == null) {
                req.setAttribute("msg", "Payment not found!");
                req.getRequestDispatcher("admin.jsp").forward(req, resp);
                break;
            }

            pay.setStatus(req.getParameter("status"));

            boolean payUpdated = pdao.updatePayment(pay);
            req.setAttribute("msg", 
                    payUpdated ? "Payment status updated!" : "Failed to update payment status!");

            req.getRequestDispatcher("admin.jsp").forward(req, resp);
            break;

        default:
            req.getRequestDispatcher("admin.jsp").forward(req, resp);
        }
    }
}
