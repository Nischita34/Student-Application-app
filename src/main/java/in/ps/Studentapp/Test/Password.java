package in.ps.Studentapp.Test;

import java.util.Scanner;

import in.ps.Studentapp.dao.*;
import in.ps.Studentapp.dto.Student;

public class Password {
   public static void forgot() {
	   StudentDAO sdao = new StudentDAOImp();
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter the phone number");
	   long phone = sc.nextLong();
	   System.out.println("Enter the mail");
	   String mail = sc.next();
	   Student s = sdao.getStudent(phone,mail);
	   if(s!=null) {
		   System.out.println("Enter password");
		   String password = sc.next();
		   System.out.println("confirm password");
		   String confirmpassword = sc.next();
		   if(password.equals(confirmpassword)){
			   s.setPassword(confirmpassword);
			   boolean result = sdao.updateStudent(s);
			   if(result) {
			   System.out.println("password updated successfully");
		   }
		   else {
			   System.out.println("failed to update paswword");
		   }
		   }
		   else {
			   System.out.println("password missmatch");
		   }
	  
	   }
	   else {
		   System.out.println("account does not exits");
	   }
   }
}
