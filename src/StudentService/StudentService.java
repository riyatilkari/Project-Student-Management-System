package StudentService;
import java.io.*;
import java.util.ArrayList;

import Student.Student;



public class StudentService {
	 private ArrayList<Student> students = new ArrayList<>();
	    private final String FILE_NAME = "students.txt";

	    public StudentService() {
	        loadFromFile();
	    }

	    public void addStudent(Student student) {
	        students.add(student);
	        saveToFile();
	    }

	    public void viewStudents() {
	        if (students.isEmpty()) {
	            System.out.println("No students found.");
	            return;
	        }

	        for (Student s : students) {
	            System.out.println("Roll No: " + s.getRollNo() +
	                    ", Name: " + s.getName() +
	                    ", Marks: " + s.getMarks());
	        }
	    }
	    public Student searchStudent(int rollNo) {
	        for (Student s : students) {
	            if (s.getRollNo() == rollNo) {
	                return s;
	            }
	        }
	        return null;
	    }

	    public boolean deleteStudent(int rollNo) {
	        boolean removed = students.removeIf(s -> s.getRollNo() == rollNo);
	        if (removed) {
	            saveToFile();
	        }
	        return removed;
	    }
	    
	    private void saveToFile() {
	        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
	            for (Student s : students) {
	                pw.println(s);
	            }
	        } catch (IOException e) {
	            System.out.println("Error saving file.");
	        }
	    }
	    private void loadFromFile() {
	        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
	            String line;
	            while ((line = br.readLine()) != null) {
	                students.add(Student.fromString(line));
	            }
	        } catch (IOException e) {
	            System.out.println("No previous data found.");
	        }
	    }

		

}
