package Student;

public class Student {
	 private int rollNo;
	    private String name;
	    private double marks;

	    public Student(int rollNo, String name, double marks) {
	        this.rollNo = rollNo;
	        this.name = name;
	        this.marks = marks;
	    }

	    public int getRollNo() {
	        return rollNo;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getMarks() {
	        return marks;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public void setMarks(double marks) {
	        this.marks = marks;
	    }

	    @Override
	    public String toString() {
	        return rollNo + "," + name + "," + marks;
	    }
	    
	    public static Student fromString(String data) {
	        String[] parts = data.split(",");
	        return new Student(
	                Integer.parseInt(parts[0]),
	                parts[1],
	                Double.parseDouble(parts[2])
	        );
	    }

}
