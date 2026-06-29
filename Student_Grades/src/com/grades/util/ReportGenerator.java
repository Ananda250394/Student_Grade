package com.grades.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.Date;

import com.grades.model.Student;

public class ReportGenerator {
	
	private String repeat(String str, int count) {
		return String.join("",Collections.nCopies(count,str));
	}

	public void genrateConsoleReport(List<Student> students) {
		
		String line = repeat("=",60);
		System.out.println("\n" + line);
		System.out.println("Student Grade Report");
		System.out.println(line);

		if (students.isEmpty()) {

			System.out.println("No students in the System");
			return;
		}

		List<Student> sorted = new ArrayList<>(students);
		Collections.sort(sorted);

		System.out.printf("%-10s %-20s %-10s %-8s %s%n", "ID", "Name", "Average", "Grade", "Status");
		System.out.println(repeat("-", 60));

		for (Student s : sorted) {

			System.out.println(s);
		}

		System.out.println(repeat("-",60));
		long passCount = students.stream().filter(Student::isPassing).count();
		long failCount = students.size() - passCount;
		double passRate = students.size() > 0 ? (passCount * 100 / students.size()) : 0;

		System.out.printf(" pass : %d | Fail: %d | Total: %d%n", passCount, failCount, students.size());

		System.out.printf("pass Rate: %.1f%%%n", passRate);

		System.out.println(line);

	}

	public void saveReportToFile(List<Student> students, String filename) {
		String line = repeat("=",60);

		try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

			writer.println(line);
			writer.println("Student Grade Report");
			writer.println(line);
			writer.println("Generated: " + new Date());
			writer.println(line);

			if (students.isEmpty()) {

				writer.println("No students in the system");
				return;
			}

			List<Student> sorted = new ArrayList<>(students);
			Collections.sort(sorted);

			writer.printf("%-10s %-20s %-10s %-8s %s%n", "ID", "Name", "Average", "Grade", "Status");
			writer.println(repeat("-", 60));

			for (Student s : sorted) {

				writer.println(s);
			}

			writer.println(repeat("-",60));
			long passCount = students.stream().filter(Student::isPassing).count();
			long failCount = students.size() - passCount;
			double passRate = students.size() > 0 ? (passCount * 100.0 / students.size()) : 0;

			writer.printf("pass: %d | Fail: %d | Total: %d%n", passCount, failCount, students.size());
			writer.printf("pass Rate: %.1f%%%n", passRate);
			writer.println(line);

			System.out.println("Report save to: " + filename);

		} catch (IOException e) {
			// TODO: handle exception
			System.err.println("Error on saving report");
		}

	}

	public String generateStudentDetailReport(Student student) {
		
		 String line = repeat("=", 40);

		StringBuilder report = new StringBuilder();

		report.append("\n STUDENT DETAIL REPORT");
		report.append(line).append("\n");
		report.append("ID: ").append(student.getId()).append("\n");
		report.append("Name: ").append(student.getName()).append("\n");
		report.append("Average: ").append(String.format("%.1f%%", student.getAverage())).append("\n");
		report.append("Grade: ").append(student.getLetterGrade()).append("\n");
		report.append("Ststus: ").append(student.isPassing() ? "pass" : "Fail").append("\n");
		report.append("Subject & grades: \n");

		Map<String, Double> grades = student.getGrades();
		if (grades.isEmpty()) {

			report.append("No grades entered yet. \n");
		}

		else {

			grades.forEach((subject, grade) -> report.append(String.format(" %-15s: %.1f\n", subject, grade)));
		}

		report.append(line);

		return report.toString();

	}

	public String generateSummaryReport(List<Student> students) {
		   String line = repeat("=", 40);

		StringBuilder report = new StringBuilder();

		report.append("\n Summary Report\n");
		report.append(line).append("\n");

		int total = students.size();
		if (total == 0) {

			report.append("No student in the system.\n");
			return report.toString();
		}

		long passCount = students.stream().filter(Student::isPassing).count();
		long failCount = total - passCount;
		double passRate = (passCount * 100.0 / total);

		OptionalDouble avgAverage = students.stream().mapToDouble(Student::getAverage).average();

		report.append("Total Student: ").append(total).append("\n");
		report.append("Passing: ").append(passCount).append("\n");
		report.append("Failing: ").append(failCount).append("\n");
		report.append("Pass Rate: ").append(String.format("%.1f%%", passRate)).append("\n");
		report.append("Overall Average")
				.append(avgAverage.isPresent() ? String.format("%.1f%%", avgAverage.getAsDouble()) : "N/A")
				.append("\n");
		report.append(line);

		return report.toString();

	}

}
