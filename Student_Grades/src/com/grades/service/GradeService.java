package com.grades.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import com.grades.model.Student;
import com.grades.util.ReportGenerator;

public class GradeService {

	private List<Student> students = new ArrayList<>();
	private ReportGenerator reportGenrator = new ReportGenerator();

	public void addStudent(String id, String name) {

		boolean exists = students.stream().anyMatch(s -> s.getId().equals(id));

		if (exists) {

			throw new IllegalArgumentException("Student id exits: " + id);

		}

		students.add(new Student(id, name));
		System.out.println("Student Added: " + name + " ( ID :" + id + ")");

	}

	public Student findById(String id) {

		return students.stream().filter(s -> s.getId().equals(id)).findFirst()
				.orElseThrow(() -> new NoSuchElementException("Student Not found: " + id));

	}

	public void enterGrade(String id, String subject, double grade) {

		try {
			Student student = findById(id);
			student.addGrade(subject, grade);
			System.out.printf("Grade added for %s (%s): %s = %.1f%n", student.getName(), id, subject, grade);
		} catch (IllegalArgumentException | NoSuchElementException e) {
			System.out.println("Error: " + e.getMessage());
		}

	}

	public List<Student> gerStudentSortedByAverage() {

		List<Student> sorted = new ArrayList<>(students);
		Collections.sort(sorted);
		return sorted;

	}

	public List<Student> getAllStudents() {

		return new ArrayList<>(students);
	}

	public boolean removeStudent(String id) {

		boolean removed = students.removeIf(s -> s.getId().equals(id));

		if (removed) {

			System.out.println("Student Removed " + id);
		}

		return removed;
	}

	public Map<String, Object> getStatistics() {

		Map<String, Object> stats = new HashMap<>();
		stats.put("totalStudent", students.size());

		if (!students.isEmpty()) {

			DoubleSummaryStatistics gradeStats = students.stream().mapToDouble(Student::getAverage).summaryStatistics();
			stats.put("averageOfAverage", gradeStats.getAverage());
			stats.put("highestAverage", gradeStats.getMax());
			stats.put("lowestAverage", gradeStats.getMin());
			stats.put("passcount", students.stream().filter(Student::isPassing).count());
			stats.put("Failcount", students.size() - students.stream().filter(Student::isPassing).count());

		}

		return stats;
	}

	public void printReport() {

		reportGenrator.genrateConsoleReport(students);
	}

	public void saveReportToFile(String filename) {

		reportGenrator.saveReportToFile(students, filename);
	}

	public int getStudentCount() {

		return students.size();
	}

	public void clearAllStudent() {
		students.clear();
		System.out.println("All student cleared");
	}

}
