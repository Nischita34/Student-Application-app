package in.ps.Studentapp.Test;

import java.util.Scanner;
import in.ps.Studentapp.dao.StudentDAOImp;
import in.ps.Studentapp.dto.Student;

public class Update {

	public static void update(Student s) {
	    Scanner sc = new Scanner(System.in);
	    StudentDAOImp sdao = new StudentDAOImp();

	  
	    Student current = sdao.getStudent(s.getPhone(), s.getEmail());

	    int ch = 0;

	    do {
	        System.out.println("\n--- Update Account Details ---");
	        System.out.println("1. Update Name");
	        System.out.println("2. Update Email");
	        System.out.println("3. Update Password");
	        System.out.println("4. Exit Update Menu");
	        System.out.print("Enter your choice: ");

	        ch = sc.nextInt();
	        sc.nextLine();

	        switch (ch) {

	            case 1:
	                System.out.print("Enter new name: ");
	                s.setName(sc.nextLine());
	                sdao.updateStudent(s);
	                System.out.println("Name updated successfully!");
	                break;

	            case 2:
	                System.out.print("Enter new email: ");
	                s.setEmail(sc.nextLine());
	                sdao.updateStudent(s);
	                System.out.println("Email updated successfully!");
	                break;

	            case 3:
	                System.out.print("Enter new password: ");
	                s.setPassword(sc.nextLine());
	                sdao.updateStudent(s);
	                System.out.println("Password updated successfully!");
	                break;

	            case 4:
	                System.out.println("Returning to main menu...");
	                break;

	            default:
	                System.out.println("Invalid option!");
	        }

	    } while (ch != 4);
	}
}