import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GradeTracker tracker = new GradeTracker();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       STUDENT GRADE TRACKER");
            System.out.println("======================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Class Statistics");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    tracker.addStudent();
                    break;

                case 2:
                    tracker.viewStudents();
                    break;

                case 3:
                    tracker.searchStudent();
                    break;

                case 4:
                    tracker.updateStudent();
                    break;

                case 5:
                    tracker.deleteStudent();
                    break;

                case 6:
                    tracker.displayStatistics();
                    break;

                case 7:
                    System.out.println("\nThank You for Using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please enter a number between 1 and 7.");
            }

        } while (choice != 7);

        sc.close();
    }
}