package in.ps.Studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ps.Studentapp.Connection.Connector;
import in.ps.Studentapp.dto.Student;

public class StudentDAOImp implements StudentDAO {
	Connection con = Connector.requestConnection();

	@Override
	public boolean insertStudent(Student s) {
		String query = "INSERT INTO STUDENT VALUES(0,?,?,?,?,SYSDATE())";
		int i = 0;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1,s.getName());
			ps.setLong(2, s.getPhone());
			ps.setString(3, s.getEmail());
			ps.setString(4, s.getPassword());
			i=ps.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}
		else {
			return false;
		}
	}

	@Override
	public boolean updateStudent(Student s) {
		// TODO Auto-generated method stub
		String query = "UPDATE STUDENT SET NAME=?,PHONE=?,EMAIL=?,PASSWORD=?,DATE=? WHERE ID=?";
		int i = 0;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, s.getName());
			ps.setLong(2, s.getPhone());
			ps.setString(3, s.getEmail());
			ps.setString(4, s.getPassword());
			ps.setString(5, s.getDate());  
			ps.setInt(6, s.getId());
			  i = ps.executeUpdate();

		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}
		else {
			return false;
		}
		
	}

	@Override
	public boolean deleteStudent(int id) {
	    String query = "DELETE FROM STUDENT WHERE ID=?";
	    int i = 0;
	    try {
	    	PreparedStatement ps = con.prepareStatement(query); 
	        ps.setInt(1, id);
	        i = ps.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    if( i > 0) {
	    	return true;
	    }
	    else {
	    	return false;
	    }
	}


	@Override
	public Student getStudent(String mail, String password) {
		 String query = "SELECT * FROM STUDENT WHERE EMAIL=? AND PASSWORD=?";
		 Student s = null; 
		 try {
			  PreparedStatement ps = con.prepareStatement(query);
			  ps.setString(1, mail);
			  ps.setString(2, password);
			  ResultSet rs = ps.executeQuery();
			  while(rs.next()) {
				  s = new Student();
				  s.setId(rs.getInt("id"));
				  s.setName(rs.getString("Name"));
				  s.setPhone(rs.getLong("phone"));
				  s.setEmail(rs.getString("email"));
				  s.setPassword(rs.getString("password"));
				  s.setDate(rs.getString("date"));
			  }
			  
		  }
		  catch( SQLException e) {
			  e.printStackTrace();
		  }
		return s;
		
	}
	public Student getStudentById(int id) {
	    Student s = null;
	    String query = "SELECT * FROM STUDENT WHERE ID=?";
	    try {
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            s = new Student();
	            s.setId(rs.getInt("id"));
	            s.setName(rs.getString("name"));
	            s.setPhone(rs.getLong("phone"));
	            s.setEmail(rs.getString("email"));
	            s.setPassword(rs.getString("password"));
	            s.setDate(rs.getString("date"));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return s;
	}

	@Override
	public Student getStudent(long phone, String mail) {
		String query = "SELECT * FROM STUDENT WHERE PHONE=? AND EMAIL=?";
		Student s = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setLong(1, phone);
			ps.setString(2, mail);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				s = new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("Name"));
				s.setPhone(rs.getLong("phone"));
				s.setEmail(rs.getString("email"));
				s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));		
			}

		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		  
		  return s;
	}

	@Override
	public ArrayList<Student> getStudent() {
		ArrayList<Student> list = new ArrayList<>();
		Student s = null;
		String query = "SELECT * FROM STUDENT";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			 ResultSet rs = ps.executeQuery();
			 while(rs.next()) {
				 s = new Student();
				 s.setId(rs.getInt("id"));
				 s.setName(rs.getString("Name"));
				 s.setPhone(rs.getLong("phone"));
				 s.setEmail(rs.getString("email"));
				 s.setPassword(rs.getString("password"));
				 s.setDate(rs.getString("date"));
				 list.add(s);
			 }
			 return list;
		}
			 catch(SQLException e) {
				 e.printStackTrace();
			
			 
		}
		
		return null;
	}

}
