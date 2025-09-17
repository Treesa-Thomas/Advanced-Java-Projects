package University.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import University.Model.Course;
public class CourseDAO {


	    private final Connection conn;

	    public CourseDAO(Connection conn) {
	        this.conn = conn;
	    }

	    public void addCourse(String title, int credits) throws SQLException {
	        String sql = "INSERT INTO courses(title, credits) VALUES (?, ?)";
	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, title);
	            ps.setInt(2, credits);
	            ps.executeUpdate();
	        }
	    }

	    public List<Course> getAllCourses() throws SQLException {
	        List<Course> list = new ArrayList<>();
	        String sql = "SELECT * FROM courses";
	        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new Course(rs.getInt("course_id"), rs.getString("title"), rs.getInt("credits")));
	            }
	        }
	        return list;
	    }
	}

