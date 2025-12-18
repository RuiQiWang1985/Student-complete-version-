import java.util.ArrayList;
import java.util.List;

/**
 * Teacher function class
 * Function: Manages teacher IDs, queries single/all students' scores with sorting support
 * @author Developer
 * @version 1.1
 */
public class Teacher {
    // Static list to store teacher IDs
    private static List<String> teacherIDs = new ArrayList<>();

    /**
     * Initialize teacher data with predefined IDs
     */
    public static void initTeachers() {
        teacherIDs.add("001");
        teacherIDs.add("002");
        teacherIDs.add("003");
    }

    /**
     * Verify if teacher ID exists
     */
    public static boolean checkTeacherID(String teacherID) {
        return teacherIDs.contains(teacherID);
    }

    /**
     * Display all student scores in original order
     */
    public static void showAllStudentScores() {
        List<String> studentIDs = Student.getStudentIDs();
        String[] scores = Student.getScores();
        ArrayList<String> studentNames = Student.getStudentNames();

        if (studentIDs.isEmpty()) {
            System.out.println("No student score data available");
            return;
        }

        System.out.println("\n=== All Student Scores (Original Order) ===");
        System.out.println("ID\tName\tScore");
        System.out.println("----------------------");
        for (int i = 0; i < studentIDs.size(); i++) {
            System.out.println(studentIDs.get(i) + "\t" + studentNames.get(i) + "\t" + scores[i]);
        }
    }

    /**
     * NEW: Display students sorted by score (high to low)
     */
    public static void showSortedStudentScores() {
        ArrayList<String[]> sortedStudents = Student.getStudentsSortedByScore();

        if (sortedStudents.isEmpty()) {
            System.out.println("No student score data available");
            return;
        }

        System.out.println("\n=== Student Score Ranking (High to Low) ===");
        System.out.println("Rank\tID\tName\tScore");
        System.out.println("--------------------------");
        for (int i = 0; i < sortedStudents.size(); i++) {
            String[] student = sortedStudents.get(i);
            System.out.println((i + 1) + "\t" + student[0] + "\t" + student[1] + "\t" + student[2]);
        }
    }

    /**
     * Display single student's score information
     */
    public static void showSingleStudentScore(String studentID) {
        if (Student.checkStudentID(studentID)) {
            String score = Student.getScore(studentID);
            String name = Student.getName(studentID);
            System.out.println("ID: " + studentID + ", Name: " + name + ", Score: " + score);
        } else {
            System.out.println("Student ID does not exist");
        }
    }
}
