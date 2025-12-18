import java.util.Scanner;

/**
 * Main entry class of the program
 * @author Developer
 * @version 1.1
 */
public class Main {
    public static void main(String[] args) {
        // Initialize data
        Teacher.initTeachers();
        Student.initStudents();

        Scanner input = new Scanner(System.in);

        System.out.println("Please choose your identity");
        System.out.println("1. Teacher");
        System.out.println("2. Student");

        String choice = input.next();

        // Student identity processing
        if ("2".equals(choice)) {
            System.out.println("Welcome to check your scores");
            System.out.println("Please enter your student ID");
            String studentID = input.next();

            if (Student.checkStudentID(studentID)) {
                System.out.println("Hello! Here are your scores");
                String name = Student.getName(studentID);
                String score = Student.getScore(studentID);
                System.out.println("Name: " + name + ", Score: " + score);
            } else {
                System.out.println("Sorry, student not found");
            }
        }
        // Teacher identity processing with sorting option
        else if ("1".equals(choice)) {
            System.out.println("Welcome to check student scores");
            System.out.println("Please enter your teacher ID");
            String teacherID = input.next();

            if (Teacher.checkTeacherID(teacherID)) {
                System.out.println("Hello! Please choose query method");
                System.out.println("1. Query single student score");
                System.out.println("2. View all student scores (original order)");
                System.out.println("3. View score ranking (high to low)");  // New sorting option

                String queryChoice = input.next();

                if ("1".equals(queryChoice)) {
                    System.out.println("Please enter student ID");
                    Teacher.showSingleStudentScore(input.next());
                } else if ("2".equals(queryChoice)) {
                    Teacher.showAllStudentScores();
                } else if ("3".equals(queryChoice)) {
                    Teacher.showSortedStudentScores();  // Call sorting function
                } else {
                    System.out.println("Invalid query choice");
                }
            } else {
                System.out.println("Sorry, teacher not found");
            }
        } else {
            System.out.println("Invalid identity choice");
        }

        input.close();
    }
}