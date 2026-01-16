package in.ps.Studentapp.Test;

import java.util.Scanner;

import in.ps.Studentapp.dao.StudentDAO;
import in.ps.Studentapp.dao.StudentDAOImp;
import in.ps.Studentapp.dto.Student;

public class Signup {
	public static void signup() {
		Student s = new Student();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name");
		s.setName(sc.next());
		System.out.println("Enter phone number");
		s.setPhone(sc.nextLong());
		System.out.println("Enter mail");
		s.setEmail(sc.next());
		System.out.println("set password");
		String password = sc.next();
		System.out.println("confirm password");
		String confirmpassword = sc.next();
		if(password.equals(confirmpassword)) {
			s.setPassword(password);
			StudentDAO sdao = new StudentDAOImp();
			boolean result = sdao.insertStudent(s);
			if(result) {
				System.out.println("data saved sucessfully");
			}
			else {
				System.out.println("failed to save the data");
			}
		}
		else {
			System.out.println("Password Mismatch");
		}
		
		
		
	}

}
