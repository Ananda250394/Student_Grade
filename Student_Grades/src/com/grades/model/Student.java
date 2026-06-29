package com.grades.model;

import java.util.HashMap;
import java.util.Map;

public class Student implements Comparable<Student> {

	private String id;
	private String name;
	private Map<String, Double> grades = new HashMap<>();

	public Student(String id, String name) {
		this.id = id;
		this.name = name;

	}

	// getter

	public String getId() {
		return id;
	}

	public String getName() {

		return name;

	}

	public Map<String, Double> getGrades() {

		return grades;
	}

	public void addGrade(String subject, double grade) {

		if (grade < 0 || grade > 100) {

			throw new IllegalArgumentException("The Grade must between 0 to 100");
		}

		grades.put(subject, grade);
	}

	public double getAverage() {

		if (grades.isEmpty())

			return 0;

		return grades.values().stream().mapToDouble(Double::doubleValue).average().orElse(0);

	}

	public boolean isPassing() {
		return getAverage() >= 50;
	}

	public String getLetterGrade() {
		double avg = getAverage();
		if (avg >= 90)
			return "A";
		if (avg >= 80)
			return "B";
		if (avg >= 70)
			return "C";
		if (avg >= 50)
			return "D";
		return "F";

	}

	@Override
	public int compareTo(Student other) {

		return Double.compare(other.getAverage(), this.getAverage());
	}

	@Override
	public String toString() {

		return String.format("%-10s %-20s Avg:%.1f%% Grade: %s %s", id, name, getAverage(), getLetterGrade(),
				isPassing() ? "Pass" : "Fail");
	}

}
