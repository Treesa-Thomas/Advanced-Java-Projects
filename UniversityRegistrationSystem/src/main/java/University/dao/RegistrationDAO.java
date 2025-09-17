package University.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import University.Model.Registration;

public class RegistrationDAO {
	
	
	
	    private final Connection conn;

	    public RegistrationDAO(Connection conn) {
	        this.conn = conn;
	    }

	    public void registerStudent(int studentId, int courseId) throws SQLException {
	        String sql = "INSERT INTO registrations(student_id, course_id) VALUES (?, ?)";
	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, studentId);
	            ps.setInt(2, courseId);
	            ps.executeUpdate();
	        }
	    }

	    public List<Registration> getAllRegistrations() throws SQLException {
	        List<Registration> list = new ArrayList<>();
	        String sql = "SELECT * FROM registrations";
	        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new Registration(rs.getInt("student_id"), rs.getInt("course_id")));
	            }
	        }
	        return list;
	    }
	}

