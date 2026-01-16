package in.ps.Studentapp.Test;

import java.util.Scanner;

import in.ps.Studentapp.Admin.Admin;
import in.ps.Studentapp.dao.*;

import in.ps.Studentapp.dto.Student;

public class Login {
	public static void login() {
		StudentDAO sdao = new StudentDAOImp();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the mail");
		String mail = sc.next();
		System.out.println("Enter password");
		String password = sc.next();
		Student s = sdao.getStudent(mail,password);
		if(s!=null) {
			System.out.println("login successfully");
		if(s.getId()==1) {
				Admin.admin(s);
			}
		else {
			App.option(s);
		}
		}
		else {
		}
			System.out.println("failed to login");
		}
		
	}


