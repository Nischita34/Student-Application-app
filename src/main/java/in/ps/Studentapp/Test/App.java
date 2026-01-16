package in.ps.Studentapp.Test;

import java.util.ArrayList;
import java.util.Scanner;

import in.ps.Studentapp.dao.CoursesDAOImpl;
import in.ps.Studentapp.dao.PaymentDAOImpl;
import in.ps.Studentapp.dao.StudentDAOImp;
import in.ps.Studentapp.dto.Courses;
import in.ps.Studentapp.dto.Payment;
import in.ps.Studentapp.dto.Student;

public class App {
	public static void option(Student s) {
		StudentDAOImp sdao = new StudentDAOImp();
		CoursesDAOImpl cdao = new CoursesDAOImpl();
		PaymentDAOImpl pdao = new PaymentDAOImpl();
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		System.out.println("Gday" + s.getName());
		do {
			ArrayList<Payment> payment = pdao.getPaymentbyStudentId(s.getId());
			System.out.println("1.view purchased course");
			System.out.println("2.buy course");
			System.out.println("3.View Account");
			System.out.println("4.update Account");
			System.out.println("5.View Payments and status");
			System.out.println();
			choice = sc.nextInt();
			sc.nextLine();
			switch (choice) {
		    case 1:
		        if (payment == null || payment.isEmpty()) {
		            System.out.println("No courses found");
		        } else {
		            for (Payment p : payment) {
		                Courses c = cdao.getCourses(p.getCourseId());
		                if ("pending".equals(p.getStatus())){ 
		                    System.out.println("Course Name : " + c.getCourseName());
		                    System.out.println("Status: " + p.getStatus());
		                    System.out.println("Course will be purchased once admin approve");
		                } else {
		                    System.out.println(c);
		                }
		            }
		        }
			
		        break;  
		    case 2 : Addcourse.buycourse(s);
		    break;
		    case 3 : System.out.println(s);
		    break;
		    case 4 : Update.update(s);
		    s = sdao.getStudentById(s.getId());
		    break;
		    case 5 : for(Payment p : payment) {
		    	System.out.println(p);
		    	
		    }
		    break;
		        
		        default:System.out.println("Invalid choice");
		}
		}
			while(choice!=6);
	
	}
}

			
	
		
		
	
