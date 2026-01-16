package in.ps.Studentapp.Admin;

import java.util.ArrayList;
import java.util.Scanner;

import in.ps.Studentapp.dao.CoursesDAOImpl;
import in.ps.Studentapp.dto.Courses;

public class CourseInfo {
    static CoursesDAOImpl cdao = new CoursesDAOImpl();
    static Scanner sc = new Scanner(System.in);
    public static Courses courseInfo()
    {    
    	ArrayList<Courses> courses = new ArrayList<Courses>();
        for(Courses c:courses) {
    	System.out.println(c);
    }
    System.out.println("Enter the Id for further steps");
    Courses c = cdao.getCourses(sc.nextInt());
    return c;
}
    public static void update() {
    	Courses c = courseInfo();
    	int choice = 0;
    	do {
    		System.out.println("Enter the field to be updated");
    		System.out.println("1.CourseName");
    		System.out.println("2.CourseInfo");
    		System.out.println("3.CourseDuration");
    		System.out.println("4.CourseFees");
    		System.out.println("5.+exit");
    		choice = sc.nextInt();
    		switch(choice) {
    		case 1 :
    			System.out.println("Enter the course Name to be updated");
    			c.setCourseName(sc.next());
    			break;
    		case 2 : System.out.println("Enter the course Info to be updated");
    		c.setCourseInfo(sc.next());
    		break;
    		case 3 : System.out.println("Enter the course Duration to be updated");
    		c.setMonth(sc.nextInt());
    		break;
    		case 4: System.out.println("Enter the course Fees to be updated");
    		c.setFees(sc.nextInt());
    		break;
    		default : System.out.println("Invalid choice");
    		}
    		boolean result = cdao.updateCourses(c);
    		if(result) {
    			System.out.println("Course updated successfully");
    		}
    		else {
    			System.out.println("failed to update course");
    		}
    		
    	}
    	while(choice!=4);
    	}
    
public static void delete() {
	Courses c = courseInfo();
	boolean result = cdao.deleteCourses(c.getCourseId());
	if(result) {
		System.out.println("course deleted successfully");
	}
	else {
		System.out.println("Failed to delete the course");
	}
	}
}
