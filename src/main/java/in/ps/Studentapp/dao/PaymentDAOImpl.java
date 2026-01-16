package in.ps.Studentapp.dao;

import java.io.ObjectInputFilter.Status;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ps.Studentapp.Connection.Connector;
import in.ps.Studentapp.dto.Payment;

public class PaymentDAOImpl implements PaymentDAO {
	Connection con = null;
	
	public PaymentDAOImpl() {
		// TODO Auto-generated constructor stub
		this.con = Connector.requestConnection();
	}

	@Override
	public boolean insertPayment(Payment p) {

	    String query = "INSERT INTO payment "
	            + "(studentId, courseId, transactionId, method, status, path, date) "
	            + "VALUES (?, ?, ?, ?, ?, ?, SYSDATE())";

	    int i = 0;

	    try {
	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, p.getStudentId());
	        ps.setInt(2, p.getCourseId());
	        ps.setLong(3, p.getTransactionId());
	        ps.setString(4, p.getMethod());
	        ps.setString(5, "PENDING");  // default status
	        ps.setString(6, p.getPath());

	        i = ps.executeUpdate();
	    }
	    catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return i > 0;
	}

	@Override
	public boolean updatePayment(Payment p) {
		 String query="UPDATE PAYMENT SET  STUDENTID=?,COURSEID=?,METHOD=?,STATUS=? WHERE PAYMENTID=?";  
		 int i=0; 
	 	 try { 
	 	  	PreparedStatement ps=con.prepareStatement(query); 
	 	  	ps.setInt(1,p.getStudentId());  
	 	  	ps.setInt(2,p.getCourseId());  	 
	 	  	ps.setString(3,p.getMethod());  
      	  	ps.setString(4,p.getStatus());  	 
	 	    ps.setInt(5,p.getPaymentId());  	  
	 	    i=ps.executeUpdate(); 
	 	 } catch (SQLException e) {  	  
	 	 } 
	 	 if(i>0) {  	
	 		 return true; 
	 	 }
 
	 	 else {  
	 		 return false; 
	 	 }
	 	 } 
	 	


	
	@Override
	public boolean deletePayment(Payment p) {
		 String query="DELETE FROM PAYMENT WHERE PAYMENTID=?"; 
	 	 int i=0; 
	 	 try { 
	  	  	PreparedStatement ps=con.prepareStatement(query); 
	  	     ps.setInt(1, p.getPaymentId());  	 
	  	  	i=ps.executeUpdate(); 
	  	 } catch (SQLException e) {  	  
	  	 } 
	  	 if(i>0) {  
	  		 return true; 
	  	 } 
	  	 else
	  	 {   	return false; 
	  }
	  	 } 

	
	@Override
	public Payment getPayment(int paymentId) {
		 Payment p=null; 
		 String query="SELECT * FROM PAYMENT WHERE PAYMENTID=?"; 
		 	 try { 
		 	  	PreparedStatement ps=con.prepareStatement(query); 
		 	  	ps.setInt(1,paymentId);  	
		 	  	ResultSet rs=ps.executeQuery();  	  
		 	  	while(rs.next()) { 
		 	  	 	p=new Payment(); 
		 	  	 	p.setPaymentId(rs.getInt("paymentId")); 
		 	  	 	p.setStudentId(rs.getInt("studentId")); 
		 	  	 	p.setCourseId(rs.getInt("CourseId")); 
		 	  	 	p.setTransactionId(rs.getLong("transactionId")); 
		 	  	 	p.setMethod(rs.getString("method")); 
		 	  	 	p.setStatus(rs.getString("status")); 
		 	  	 	p.setPath(rs.getString("path")); 
		 	  	 	p.setDate(rs.getString("date")); 
		 	  	} 
		 	 } catch (SQLException e) { 
		 		  e.printStackTrace();
		 	 } 
		 	  
		 	 return p; 
		 	} 

	

	@Override
	public ArrayList<Payment> getPaymentbyStudentId(int studentId) {
		ArrayList<Payment> payments=new ArrayList<>();
		
		String query="SELECT * FROM PAYMENT WHERE STUDENTID=?";
		Payment p=null;
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, studentId);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				p=new Payment();
				p.setPaymentId(rs.getInt("paymentid"));
				p.setStudentId(rs.getInt("studentid"));
				p.setCourseId(rs.getInt("courseid"));
				p.setTransactionId(rs.getInt("transactionid"));
				p.setMethod(rs.getString("method"));
				p.setStatus(rs.getString("status"));
				p.setPath(rs.getString("path"));
				p.setDate(rs.getString("date"));
				payments.add(p);
		} 
		}catch (SQLException e) {
			
			e.printStackTrace();
		}
		return payments;
	}
	
	   

	@Override
	public ArrayList<Payment> getPayment() {
		   ArrayList<Payment> payments = new ArrayList<>();
		 Payment p=null; 
	 	 String query="SELECT * FROM PAYMENT";  	 
	 	 try { 
	 	  	PreparedStatement ps=con.prepareStatement(query); 
	 	  	ResultSet rs=ps.executeQuery();  	  
	 	  	while(rs.next()) { 
	 	  	 	p=new Payment(); 
	 	  	 	p.setPaymentId(rs.getInt("paymentId")); 
	 	  	 	p.setStudentId(rs.getInt("studentId")); 
	 	  	 	p.setCourseId(rs.getInt("CourseId")); 
	 	  	 	p.setTransactionId(rs.getLong("transactionId")); 
	 	  	 	p.setMethod(rs.getString("method")); 
	 	  	 	p.setStatus(rs.getString("status")); 
	 	  	 	p.setPath(rs.getString("path")); 
	 	  	 	p.setDate(rs.getString("date")); 
	 	  	 	payments.add(p); 
	 	  	} 
	 	 } catch (SQLException e) { 
	 		  e.printStackTrace();
	 	 
	 	 } 
	 	 return payments; 
	 	} 
	} 

	