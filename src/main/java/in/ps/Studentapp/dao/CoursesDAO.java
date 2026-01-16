package in.ps.Studentapp.dao;

import java.util.ArrayList;

import in.ps.Studentapp.dto.Courses;
import in.ps.Studentapp.dto.Student;

public interface CoursesDAO {
	public boolean insertCourses(Courses  c);
	public boolean updateCourses(Courses c);
	public boolean deleteCourses(int courseid);
	public Courses getCourses(int courseid);
	public ArrayList<Courses> getCourses();

}
