import java.util.ArrayList;

public class Student {

    private int studentId;
    private String studentName;
    private ArrayList<Integer> marks;

    private double average;
    private int highest;
    private int lowest;
    private String grade;

    // Constructor
    public Student(int studentId, String studentName, ArrayList<Integer> marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;

        calculateResults();
    }

    // Calculate Average, Highest, Lowest and Grade
    public void calculateResults() {

        int total = 0;

        highest = marks.get(0);
        lowest = marks.get(0);

        for (int mark : marks) {

            total += mark;

            if (mark > highest)
                highest = mark;

            if (mark < lowest)
                lowest = mark;
        }

        average = (double) total / marks.size();

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 50)
            grade = "D";
        else
            grade = "F";
    }

    // Display Student
    public void displayStudent() {

        System.out.println("---------------------------------------------");
        System.out.println("Student ID      : " + studentId);
        System.out.println("Student Name    : " + studentName);
        System.out.println("Marks           : " + marks);
        System.out.printf("Average         : %.2f\n", average);
        System.out.println("Highest Marks   : " + highest);
        System.out.println("Lowest Marks    : " + lowest);
        System.out.println("Grade           : " + grade);
        System.out.println("---------------------------------------------");
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public ArrayList<Integer> getMarks() {
        return marks;
    }

    public double getAverage() {
        return average;
    }

    public int getHighest() {
        return highest;
    }

    public int getLowest() {
        return lowest;
    }

    public String getGrade() {
        return grade;
    }

    // Update Marks
    public void setMarks(ArrayList<Integer> marks) {
        this.marks = marks;
        calculateResults();
    }
}