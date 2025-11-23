// Custom Exception
class MarksOutOfRangeException extends Exception {
    public MarksOutOfRangeException(String msg) {
        super(msg);
    }
}

class Student {
    String name;
    int marks;

    public Student(String name, int marks) throws MarksOutOfRangeException {
        if (marks < 0 || marks > 100) {
            throw new MarksOutOfRangeException("Marks must be between 0 and 100!");
        }
        this.name = name;
        this.marks = marks;
    }
}

// Main Program
public class Main3 {
    public static void main(String[] args) {

        try {
            Student s = new Student("Aman", 120);
        } catch (MarksOutOfRangeException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
