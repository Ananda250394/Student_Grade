package com.grades;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Collections;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

import com.grades.model.*;
import com.grades.service.*;
import com.grades.util.*;

public class Main {

	private static Scanner scanner = new Scanner(System.in);

	private static GradeService service = new GradeService();

	private static ReportGenerator reportGenerator = new ReportGenerator();

	private static String repeat(String str, int count) {

		return String.join("", Collections.nCopies(count, str));

	}

	public static void main(String[] args) {
		String line = repeat("=", 45);
		System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
		System.out.println(line);
		System.out.println("Version: 1.0");
		System.out.println("Packge:.com.grades");
		System.out.println(line);
		
		
		loadSampleData();
		
		
		boolean running = true;
		while(running) {
			
			displayMenu();
			
			int choice = getChoice();
			
			switch (choice) {
			case 1:
				addStudent();
				break;
			case 2:
				enterGrade();
				break;
			case 3:
				viewReport();
				break;
			case 4:
				findStudent();
				break;
			case 5:
				viewStatistics();
				break;
			case 6:
				saveReport();
				break;
			case 7:
				removeStudent();
				break;
			case 8:
				viewDetailedStudent();
				break;
			case 9:
				System.out.println("Goodbye");
				running = false;
				break;

			default:
				System.out.println("Invalid Option, please choose 1-9");
				break;
			}
		}
		
		scanner.close(); 
		}
		
		
		private static void displayMenu() {
			
			  System.out.println("\n📋 MAIN MENU:");
		        System.out.println("  ┌─────────────────────────────────────┐");
		        System.out.println("  │  1. Add Student                     │");
		        System.out.println("  │  2. Enter Grade                     │");
		        System.out.println("  │  3. View Report                     │");
		        System.out.println("  │  4. Find Student                    │");
		        System.out.println("  │  5. View Statistics                 │");
		        System.out.println("  │  6. Save Report to File             │");
		        System.out.println("  │  7. Remove Student                  │");
		        System.out.println("  │  8. View Detailed Student Report    │");
		        System.out.println("  │  9. Exit                           │");
		        System.out.println("  └─────────────────────────────────────┘");
		        System.out.print("Choose an option (1-9): ");
		}
		
		
		private static int getChoice() {
			
		try {
			return Integer.parseInt(scanner.nextLine());
			
		} catch (NumberFormatException e) {
			return -1;
		}
			
		}
		
		
		private static void addStudent() {
			
			System.out.println("\n ADD NEW STUDENT");
			System.out.println(repeat("-",30));
			
			System.out.println("Enter Student ID: ");
			String id = scanner.nextLine().trim();
			
			if (id.isEmpty()) {
				System.out.println("ID cannot be empty");
				return;
				
			}
			
			System.out.println("Enter Student Name: ");
			String name = scanner.nextLine().trim();
			
			if (name.isEmpty()) {
				
				System.out.println("Name cannot be Display");
				return;
			}
			
			try {
				service.addStudent(id, name);
			} catch (IllegalArgumentException e) {
				System.out.println("Error" + e.getMessage());
			}
			
		}
		
		
		private static void enterGrade() {
			System.out.println("Enter Grade");
			System.out.println(repeat("-",30));
			
			System.out.println("Enter Student ID");
			String id = scanner.nextLine().trim();
			
			try {
				Student student = service.findById(id);
				System.out.println("Student: " + student.getName());
			} catch (NoSuchElementException e) {
				System.out.println(e.getMessage());
				return;
			}
			
			System.out.println("Enter Subject");
			String subject = scanner.nextLine().trim();
			
			if(subject.isEmpty()) {
				System.out.println("Subjecht cannot be empty");
				return;
				
			}
			
			System.out.println("Enter Grade (0-100): ");
			try {
				
				double grade = Double.parseDouble(scanner.nextLine());
				service.enterGrade(id, subject, grade);
			} catch (Exception e) {
				System.out.println("Invalid grade format. please enter a number");
			}
			
		}
		
		private static void viewReport() {
			
			service.printReport();
		}
		
		  private static void findStudent() {
		        System.out.println("\n🔍 FIND STUDENT");
		        System.out.println(repeat("-", 30));
		        
		        System.out.print("Enter Student ID: ");
		        String id = scanner.nextLine().trim();
		        
		        try {
		            Student student = service.findById(id);
		            System.out.println("\n📌 Student Found:");
		            System.out.println("ID: " + student.getId());
		            System.out.println("Name: " + student.getName());
		            System.out.println("Average: " + String.format("%.1f%%", student.getAverage()));
		            System.out.println("Grade: " + student.getLetterGrade());
		            System.out.println("Status: " + (student.isPassing() ? "✅ PASS" : "❌ FAIL"));
		            System.out.println("\n📚 Grades:");
		            Map<String, Double> grades = student.getGrades();
		            if (grades.isEmpty()) {
		                System.out.println("  No grades entered yet.");
		            } else {
		                for (Map.Entry<String, Double> entry : grades.entrySet()) {
		                    System.out.printf("  %-15s: %.1f%n", entry.getKey(), entry.getValue());
		                }
		            }
		        } catch (NoSuchElementException e) {
		            System.out.println("❌ " + e.getMessage());
		        }
		    }
		  
		  private static void viewStatistics() {
		        System.out.println(reportGenerator.generateSummaryReport(service.getAllStudents()));
		    }
		  
		  private static void saveReport() {
		        System.out.println("\n💾 SAVE REPORT");
		        System.out.println(repeat("-", 30));
		        
		        System.out.print("Enter filename (default: report.txt): ");
		        String filename = scanner.nextLine().trim();
		        
		        if (filename.isEmpty()) {
		            filename = "report.txt";
		        }
		        
		        // Add.txt extension if not present
		        if (!filename.endsWith(".txt")) {
		            filename += ".txt";
		        }
		        
		        service.saveReportToFile(filename);
		    }
		
		  
		  private static void removeStudent() {
		        System.out.println("\n🗑️ REMOVE STUDENT");
		        System.out.println(repeat("-", 30));
		        
		        System.out.print("Enter Student ID to remove: ");
		        String id = scanner.nextLine().trim();
		        
		        try {
		            Student student = service.findById(id);
		            System.out.print("Are you sure you want to remove " + student.getName() + "? (y/n): ");
		            String confirm = scanner.nextLine().trim().toLowerCase();
		            if (confirm.equals("y") || confirm.equals("yes")) {
		                boolean removed = service.removeStudent(id);
		                if (removed) {
		                    System.out.println("✅ Student removed successfully.");
		                }
		            } else {
		                System.out.println("❌ Operation cancelled.");
		            }
		        } catch (NoSuchElementException e) {
		            System.out.println("❌ " + e.getMessage());
		        }
		    }
		  
		  private static void viewDetailedStudent() {
		        System.out.println("\n📄 DETAILED STUDENT REPORT");
		        System.out.println(repeat("-", 30));
		        
		        System.out.print("Enter Student ID: ");
		        String id = scanner.nextLine().trim();
		        
		        try {
		            Student student = service.findById(id);
		            String report = reportGenerator.generateStudentDetailReport(student);
		            System.out.println(report);
		        } catch (NoSuchElementException e) {
		            System.out.println("❌ " + e.getMessage());
		        }
		    }
		  
	

		  
		    private static void loadSampleData() {
		        System.out.println("\n📚 Loading sample data...");
		        try {
		            // Add sample students
		            service.addStudent("S001", "Alice Johnson");
		            service.addStudent("S002", "Bob Smith");
		            service.addStudent("S003", "Charlie Brown");
		            service.addStudent("S004", "Diana Ross");
		            service.addStudent("S005", "Evan Wright");
		            service.addStudent("S006", "Fiona Chen");
		            
		            // Add grades for each student
		            String[][] gradeData = {
		                {"S001", "Math", "85"}, {"S001", "Science", "92"}, {"S001", "English", "78"},
		                {"S002", "Math", "45"}, {"S002", "Science", "52"}, {"S002", "English", "48"},
		                {"S003", "Math", "95"}, {"S003", "Science", "88"}, {"S003", "English", "91"},
		                {"S004", "Math", "65"}, {"S004", "Science", "70"}, {"S004", "English", "68"},
		                {"S005", "Math", "78"}, {"S005", "Science", "82"}, {"S005", "English", "75"},
		                {"S006", "Math", "55"}, {"S006", "Science", "60"}, {"S006", "English", "58"}
		            };
		            
		            for (String[] data : gradeData) {
		                service.enterGrade(data[0], data[1], Double.parseDouble(data[2]));
		            }
		            
		            System.out.println("✅ " + service.getStudentCount() + " students loaded with grades!");
		        } catch (Exception e) {
		            System.out.println("ℹ️ Sample data already loaded or error occurred.");
		        }
		    }
		
	}
	
	
	
	
	


