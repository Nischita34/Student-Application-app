package in.ps.Studentapp.dao;

import java.util.ArrayList;

import in.ps.Studentapp.dto.Payment;

public interface PaymentDAO {
     public boolean insertPayment(Payment p);
     public boolean updatePayment(Payment p);
     public boolean deletePayment(Payment p);
     public Payment getPayment(int paymentId);
     public ArrayList<Payment> getPaymentbyStudentId(int StudentId);
     public ArrayList<Payment> getPayment();
}
