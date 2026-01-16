package in.ps.Studentapp.Test;

import java.util.Scanner;

import in.ps.Studentapp.Admin.CourseInfo;
import in.ps.Studentapp.dao.*;
import in.ps.Studentapp.dto.Courses;
import in.ps.Studentapp.dto.Payment;
import in.ps.Studentapp.dto.Student;

public class Addcourse {
	public static  Courses addcourse() {
		   
	     Scanner sc = new Scanner(System.in);
		 CoursesDAO cdao = new CoursesDAOImpl();
		 Courses c = new Courses();
		  System.out.println("Enter the CoursesId");
		      c.setCourseId(sc.nextInt());
		      sc.nextLine();
		  System.out.println("Enter the CoursesName");
		      c.setCourseName(sc.nextLine());
		  System.out.println("Enter the CoursesInfo");
		    c.setCourseInfo(sc.nextLine());
		  System.out.println("Enter the CoursesDuration");
		    c.setMonth(sc.nextInt());
		  System.out.println("Enter the CoursesFees");
		   c.setFees(sc.nextDouble());
		   
		   
		   boolean result =  cdao.insertCourses(c);
		   if(result) {
			   System.out.println("Courses details added successfully");
		   }
		   else {
			   System.out.println("No such courses found");
		   }
		 return c;
	}
	public static void buycourse(Student s) {

	    PaymentDAO pdao = new PaymentDAOImpl();
	    Courses c = CourseInfo.courseInfo();
	    boolean res = false;

	    if (c != null) {
	        System.out.println("Bill Amount is " + c.getFees());

	        Payment p = new Payment();
	        p.setCourseId(c.getCourseId());
	        p.setStudentId(s.getId());

	        // Transaction ID (optional)
	        // p.setTransactionId(TransactionID.generateId());

	        System.out.println("Enter the payment mode");
	        System.out.println("1. Cash");
	        System.out.println("2. UPI");
	        System.out.println("3. Credit card");
	        System.out.println("4. Debit card");

	        Scanner sc = new Scanner(System.in);        
	        int payment = sc.nextInt();                 

	        switch (payment) {
	            case 1:
	                p.setMethod("Cash");
	                break;
	            case 2:
	                p.setMethod("UPI");
	                break;
	            case 3:
	                p.setMethod("Credit Card");
	                break;
	            case 4:
	                p.setMethod("Debit Card");
	                break;
	            default:
	                System.out.println("Invalid Payment Method!");
	                return;
	        }

	        p.setStatus("pending");      
	        p.setPath("NA");

	        res = pdao.insertPayment(p);
	        if (res) {
	            System.out.println("Payment request submitted!");
	            System.out.println("Course will be added once Admin approves.");
	        } else {
	            System.out.println("Payment failed");
	        }

	    } else {
	        System.out.println("Failed to opt the course");
	    }
	}
}
