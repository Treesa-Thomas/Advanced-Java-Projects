package University.service;
import java.util.*;
import java.util.stream.Collectors;

import University.Model.Course;
import University.Model.Registration;
import University.Model.Student;
public class UniversityService {


	    public Map<Student, List<Course>> groupByStudent(List<Student> students, List<Course> courses, List<Registration> registrations) {
	        return students.stream()
	                .collect(Collectors.toMap(
	                        s -> s,
	                        s -> registrations.stream()
	                                .filter(r -> r.getStudentId() == s.getStudentId())
	                                .map(r -> courses.stream().filter(c -> c.getCourseId() == r.getCourseId()).findFirst().orElse(null))
	                                .filter(Objects::nonNull)
	                                .collect(Collectors.toList())
	                ));
	    }

	    public List<Course> filterCoursesByCredits(List<Course> courses, int minCredits) {
	        return courses.stream().filter(c -> c.getCredits() >= minCredits).collect(Collectors.toList());
	    }

	    public List<Student> getStudentsInCourse(List<Student> students, List<Registration> registrations, int courseId) {
	        return registrations.stream()
	                .filter(r -> r.getCourseId() == courseId)
	                .map(r -> students.stream().filter(s -> s.getStudentId() == r.getStudentId()).findFirst().orElse(null))
	                .filter(Objects::nonNull)
	                .collect(Collectors.toList());
	    }

	    public List<Student> sortStudents(List<Student> students) {
	        return students.stream()
	                .sorted(Comparator.comparing(Student::getYear).thenComparing(Student::getName))
	                .collect(Collectors.toList());
	    }

	    public Map<Student, Integer> calculateTotalCredits(List<Student> students, List<Course> courses, List<Registration> registrations) {
	        return groupByStudent(students, courses, registrations).entrySet().stream()
	                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().stream().mapToInt(Course::getCredits).sum()));
	    }
	}

