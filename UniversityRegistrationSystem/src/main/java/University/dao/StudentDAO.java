package University.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import University.Model.Student;
public class StudentDAO {
	
	
	    private final Connection conn;

	    public StudentDAO(Connection conn) {
	        this.conn = conn;
	    }

	    public void addStudent(String name, int year) throws SQLException {
	        String sql = "INSERT INTO students(name, year) VALUES (?, ?)";
	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, name);
	            ps.setInt(2, year);
	            ps.executeUpdate();
	        }
	    }

	    public List<Student> getAllStudents() throws SQLException {
	        List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM students";
	        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new Student(rs.getInt("student_id"), rs.getString("name"), rs.getInt("year")));
	            }
	        }
	        return list;
	    }
	}
