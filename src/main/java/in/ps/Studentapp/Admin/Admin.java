package in.ps.Studentapp.Admin;

import java.util.ArrayList;
import java.util.Scanner;

import in.ps.Studentapp.Test.Addcourse;
import in.ps.Studentapp.dao.*;
import in.ps.Studentapp.dto.Courses;
import in.ps.Studentapp.dto.Payment;
import in.ps.Studentapp.dto.Student;

public class Admin {
    public static void admin(Student s) {

        StudentDAO sdao = new StudentDAOImp();
        CoursesDAO cdao = new CoursesDAOImpl();
        PaymentDAOImpl pdao = new PaymentDAOImpl();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        System.out.println("Student Application");

        do {
            System.out.println("1.View all users");
            System.out.println("2.delete users");
            System.out.println("3.Add courses");
            System.out.println("4.update courses");
            System.out.println("5.delete courses");
            System.out.println("6.view payments");
            System.out.println("7.approve payments");
            System.out.println("8.Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    ArrayList<Student> students = sdao.getStudent();
                    for (Student st : students) {
                        System.out.println(st);
                    }
                    break;

                case 2:
                    System.out.println("Enter the id to be deleted");
                    int id = sc.nextInt();
                    boolean res = sdao.deleteStudent(id);
                    if (res) {
                        System.out.println("Id got deleted successfully");
                    } else {
                        System.out.println("No such id found");
                    }
                    break;

                case 3:
                    Addcourse.addcourse();
                    break;

                case 4:
                    CourseInfo.update();
                    break;

                case 5:
                    CourseInfo.delete();
                    break;

                case 6:
                    ArrayList<Payment> payments = pdao.getPayment();
                    for (Payment p : payments) {
                        System.out.println(p);
                    }
                    break;

                case 7:
                    ArrayList<Payment> allPayments = pdao.getPayment();
                    for (Payment pay : allPayments) {
                        System.out.println(pay);
                    }

                    System.out.println("Enter the Payment ID to update:");
                    int pid = sc.nextInt();

                    Payment selectedPayment = pdao.getPayment(pid);

                    if (selectedPayment == null) {
                        System.out.println("Invalid Payment ID!");
                        break;
                    }

                    System.out.println("1. Approve");
                    System.out.println("2. Decline");
                    int option = sc.nextInt();

                    if (option == 1) {
                        selectedPayment.setStatus("APPROVED");
                    } else if (option == 2) {
                        selectedPayment.setStatus("REJECTED");
                    } else {
                        System.out.println("Invalid response");
                        break;
                    }

                    boolean updated = pdao.updatePayment(selectedPayment);

                    if (updated) {
                        System.out.println("Payment status updated successfully!");
                    } else {
                        System.out.println("Failed to update payment status.");
                    }
                    break;

                case 8:
                    System.out.println("Going back to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            } 

        } while (choice != 8); 

    } 
} 
