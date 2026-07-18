import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Check Duplicate ID
        for (Student s : students) {
            if (s.getStudentId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Subjects: ");
        int subjects = sc.nextInt();

        while (subjects <= 0) {
            System.out.print("Invalid! Enter again: ");
            subjects = sc.nextInt();
        }

        ArrayList<Integer> marks = new ArrayList<>();

        for (int i = 1; i <= subjects; i++) {

            int mark;

            do {
                System.out.print("Enter Marks for Subject " + i + " (0-100): ");
                mark = sc.nextInt();

                if (mark < 0 || mark > 100)
                    System.out.println("Invalid Marks! Please enter between 0 and 100.");

            } while (mark < 0 || mark > 100);

            marks.add(mark);
        }

        Student student = new Student(id, name, marks);
        students.add(student);

        System.out.println("\nStudent Added Successfully!\n");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------------------");
        System.out.printf("%-8s %-20s %-10s %-10s %-10s %-8s%n",
                "ID", "NAME", "AVERAGE", "HIGH", "LOW", "GRADE");
        System.out.println("--------------------------------------------------------------------------");

        for (Student s : students) {

            System.out.printf("%-8d %-20s %-10.2f %-10d %-10d %-8s%n",
                    s.getStudentId(),
                    s.getStudentName(),
                    s.getAverage(),
                    s.getHighest(),
                    s.getLowest(),
                    s.getGrade());
        }

        System.out.println("--------------------------------------------------------------------------");
    }

    // Search Student
    public void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.getStudentId() == id) {
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Update Student
    public void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.getStudentId() == id) {

                System.out.print("Enter Number of Subjects: ");
                int subjects = sc.nextInt();

                ArrayList<Integer> marks = new ArrayList<>();

                for (int i = 1; i <= subjects; i++) {

                    int mark;

                    do {
                        System.out.print("Enter Marks for Subject " + i + ": ");
                        mark = sc.nextInt();

                        if (mark < 0 || mark > 100)
                            System.out.println("Invalid Marks!");

                    } while (mark < 0 || mark > 100);

                    marks.add(mark);
                }

                s.setMarks(marks);

                System.out.println("Marks Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Delete Student
    public void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.getStudentId() == id) {

                students.remove(s);

                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Class Statistics
    public void displayStatistics() {

        if (students.isEmpty()) {

            System.out.println("No Student Records Available.");
            return;
        }

        double totalAverage = 0;

        Student topper = students.get(0);

        Student lowestStudent = students.get(0);

        int pass = 0;
        int fail = 0;

        for (Student s : students) {

            totalAverage += s.getAverage();

            if (s.getAverage() > topper.getAverage())
                topper = s;

            if (s.getAverage() < lowestStudent.getAverage())
                lowestStudent = s;

            if (s.getAverage() >= 50)
                pass++;
            else
                fail++;
        }

        System.out.println("\n================ CLASS STATISTICS ================");

        System.out.println("Total Students : " + students.size());

        System.out.printf("Overall Average : %.2f%n",
                totalAverage / students.size());

        System.out.println("Top Performer : " + topper.getStudentName());

        System.out.printf("Highest Average : %.2f%n",
                topper.getAverage());

        System.out.printf("Lowest Average : %.2f%n",
                lowestStudent.getAverage());

        System.out.println("Pass Students : " + pass);

        System.out.println("Fail Students : " + fail);

        System.out.println("==================================================");
    }
}