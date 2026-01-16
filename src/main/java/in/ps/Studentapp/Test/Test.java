package in.ps.Studentapp.Test;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
	int choice = 0;
	Scanner sc = new Scanner(System.in);
	System.out.println("---Student portal app");
	do {
		System.out.println("1.Signup");
		System.out.println("2.login");
		System.out.println("3.forgot password");
		System.out.println("4.Exit");
		choice = sc.nextInt();
	
	switch(choice) {
	case 1:Signup.signup();
	break;
	case 2:Login.login();
	break;
	case 3:Password.forgot();
		break;
	case 4:System.out.println("application terminated successfully");
		break;
	default:System.out.println("invalid choice");
	break;
	}

	}
	while(choice!=4);
	}
	}
