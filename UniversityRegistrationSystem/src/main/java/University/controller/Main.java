package University.controller;

import java.sql.*;
import java.util.*;

import University.Model.Course;
import University.Model.Registration;
import University.Model.Student;
import University.dao.CourseDAO;
import University.dao.RegistrationDAO;
import University.dao.StudentDAO;
import University.service.UniversityService;

public class Main {

	    public static void main(String[] args) {
	        try {
	            try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (ClassNotFoundException ignored) {}

	            Connection conn = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/university_db?useSSL=false&serverTimezone=UTC",
	                "root",
	                "Password@1"
	            );

	            StudentDAO studentDAO = new StudentDAO(conn);
	            CourseDAO courseDAO = new CourseDAO(conn);
	            RegistrationDAO registrationDAO = new RegistrationDAO(conn);
	            UniversityService service = new UniversityService();

	            Scanner sc = new Scanner(System.in);
	            int choice;
	            do {
	                System.out.println("\n--- University Registration System ---");
	                System.out.println("1. Add Student");
	                System.out.println("2. Add Course");
	                System.out.println("3. Register Student for Course");
	                System.out.println("4. View All Students with Registered Courses");
	                System.out.println("5. Search Courses by Min Credits");
	                System.out.println("6. Get Students in a Course");
	                System.out.println("7. Sort Students by Year & Name");
	                System.out.println("8. Calculate Total Credits per Student");
	                System.out.println("9. Exit");
	                System.out.print("Choice: ");
	                choice = sc.nextInt();

	                switch (choice) {
	                    case 1:
	                        System.out.print("Enter Name: ");
	                        String name = sc.next();
	                        System.out.print("Enter Year: ");
	                        int year = sc.nextInt();
	                        studentDAO.addStudent(name, year);
	                        System.out.println("Student added.");
	                        break;

	                    case 2:
	                        System.out.print("Enter Course Title: ");
	                        String title = sc.next();
	                        System.out.print("Enter Credits: ");
	                        int credits = sc.nextInt();
	                        courseDAO.addCourse(title, credits);
	                        System.out.println("Course added.");
	                        break;

	                    case 3:
	                        System.out.print("Enter Student ID: ");
	                        int sid = sc.nextInt();
	                        System.out.print("Enter Course ID: ");
	                        int cid = sc.nextInt();
	                        registrationDAO.registerStudent(sid, cid);
	                        System.out.println("Registration saved.");
	                        break;

	                    case 4: {
	                        List<Student> students = studentDAO.getAllStudents();
	                        List<Course> courses = courseDAO.getAllCourses();
	                        List<Registration> regs = registrationDAO.getAllRegistrations();
	                        Map<Student, List<Course>> map = service.groupByStudent(students, courses, regs);
	                        map.forEach((s, clist) -> System.out.println(s + " -> " + clist));
	                        break;
	                    }

	                    case 5:
	                        System.out.print("Min credits: ");
	                        int min = sc.nextInt();
	                        service.filterCoursesByCredits(courseDAO.getAllCourses(), min).forEach(System.out::println);
	                        break;

	                    case 6: {
	                        System.out.print("Enter Course ID: ");
	                        int courseId = sc.nextInt();
	                        List<Student> stuInCourse = service.getStudentsInCourse(studentDAO.getAllStudents(), registrationDAO.getAllRegistrations(), courseId);
	                        stuInCourse.forEach(System.out::println);
	                        break;
	                    }

	                    case 7:
	                        service.sortStudents(studentDAO.getAllStudents()).forEach(System.out::println);
	                        break;

	                    case 8: {
	                        Map<Student, Integer> creditsMap = service.calculateTotalCredits(
	                                studentDAO.getAllStudents(), courseDAO.getAllCourses(), registrationDAO.getAllRegistrations());
	                        creditsMap.forEach((s, total) -> System.out.println(s + " -> " + total + " credits"));
	                        break;
	                    }

	                    case 9:
	                        System.out.println("Exiting...");
	                        break;

	                    default:
	                        System.out.println("Invalid choice");
	                }
	            } while (choice != 9);

	            conn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

