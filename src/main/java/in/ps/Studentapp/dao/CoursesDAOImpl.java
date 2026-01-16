package in.ps.Studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ps.Studentapp.Connection.Connector;
import in.ps.Studentapp.dto.Courses;

public class CoursesDAOImpl implements CoursesDAO {
	Connection con = null;
	
	public CoursesDAOImpl() {
		this.con = Connector.requestConnection();
	}

	@Override
	public boolean insertCourses(Courses c) {
	 String query = "INSERT INTO COURSES VALUES(0,?,?,?,?)";
	 int i = 0;
	 try {
		 PreparedStatement ps = con.prepareStatement(query);
		 ps.setString(1,c.getCourseName());
		 ps.setString(2, c.getCourseInfo());
		 ps.setInt(3, c.getMonth());
		 ps.setDouble(4, c.getFees());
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
	public boolean updateCourses(Courses c) {
		int i = 0;
		String query = "UPDATE COURSES SET COURSENAME=?,COURSEINFO=?,MONTH=?,FEES=? WHERE COURSEID=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1,c.getCourseName());
			ps.setString(2, c.getCourseInfo());
			ps.setInt(3,c.getMonth());
			ps.setDouble(4, c.getFees());
			ps.setInt(5, c.getCourseId());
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
	public boolean deleteCourses(int id) {
		int i = 0;
		String query = "DELETE FROM COURSES WHERE COURSEID=?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1,id);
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
	public Courses getCourses(int courseid) {
		String query = "SELECT * FROM COURSES WHERE COURSEID = ?";
		Courses c = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1,courseid);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				c = new Courses();
				c.setCourseId(rs.getInt(1));
				c.setCourseName(rs.getString(2));
				c.setCourseInfo(rs.getString(3));
				c.setMonth(rs.getInt(4));
				c.setFees(rs.getDouble(5));	
				
			}
		}
			catch(SQLException e) {
				e.printStackTrace();
			}
		
		
		return c;
	}
	

	@Override

	public ArrayList<Courses> getCourses() {

	    ArrayList<Courses> course = new ArrayList<>();
	    String query = "SELECT * FROM COURSES";

	    try {
	        PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Courses c = new Courses();
	            c.setCourseId(rs.getInt(1));
	            c.setCourseName(rs.getString(2));
	            c.setCourseInfo(rs.getString(3));
	            c.setMonth(rs.getInt(4));
	            c.setFees(rs.getDouble(5));

	            course.add(c);
	        }

	    } catch(SQLException e) {
	        e.printStackTrace();
	    }

	    return course;
	}
}