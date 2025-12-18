import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Student function class
 * Function: Manages student IDs and scores, provides methods for score query and sorting
 * @author Developer
 * @version 1.1
 */
public class Student {
    // Static list to store student IDs
    private static ArrayList<String> studentIDs = new ArrayList<>();
    // Static array to store student scores
    private static String[] scores;
    // Static list to store student names
    private static ArrayList<String> studentNames = new ArrayList<>();

    /**
     * Initialize student data with IDs, scores and names
     */
    public static void initStudents() {
        // Add student IDs (1-49)
        studentIDs.add("1"); studentIDs.add("2"); studentIDs.add("3"); studentIDs.add("4"); studentIDs.add("5");
        studentIDs.add("6"); studentIDs.add("7"); studentIDs.add("8"); studentIDs.add("9"); studentIDs.add("10");
        studentIDs.add("11"); studentIDs.add("12"); studentIDs.add("13"); studentIDs.add("14"); studentIDs.add("15");
        studentIDs.add("16"); studentIDs.add("17"); studentIDs.add("18"); studentIDs.add("19"); studentIDs.add("20");
        studentIDs.add("21"); studentIDs.add("22"); studentIDs.add("23"); studentIDs.add("24"); studentIDs.add("25");
        studentIDs.add("26"); studentIDs.add("27"); studentIDs.add("28"); studentIDs.add("29"); studentIDs.add("30");
        studentIDs.add("31"); studentIDs.add("32"); studentIDs.add("33"); studentIDs.add("34"); studentIDs.add("35");
        studentIDs.add("36"); studentIDs.add("37"); studentIDs.add("38"); studentIDs.add("39"); studentIDs.add("40");
        studentIDs.add("41"); studentIDs.add("42"); studentIDs.add("43"); studentIDs.add("44"); studentIDs.add("45");
        studentIDs.add("46"); studentIDs.add("47"); studentIDs.add("48"); studentIDs.add("49");

        // Initialize scores array (49 elements to match student IDs)
        scores = new String[]{"125", "89", "81", "86", "79", "109", "92", "99", "102", "86",
                "94", "91", "95", "74", "90", "78", "60", "58", "87", "59",
                "80", "62", "92", "102", "88", "65", "91", "89", "71", "104",
                "83", "108", "84", "95", "59", "78", "78", "77", "105", "64",
                "50", "110", "81", "80", "91", "85", "96", "88", "79"};

        // Generate sample names for each student
        studentNames.clear();
        String[] surnames = {"Zhang", "Li", "Wang", "Liu", "Chen", "Yang", "Zhao", "Huang", "Zhou", "Wu"};
        String[] givenNames = {"Ming", "Hua", "Qiang", "Wei", "Fang", "Na", "Lei", "Jing", "Jun", "Jie"};

        for (int i = 0; i < studentIDs.size(); i++) {
            String name = surnames[i % surnames.length] + givenNames[i % givenNames.length];
            studentNames.add(name + (i / 10 + 1));
        }
    }

    /**
     * Verify if student ID exists
     */
    public static boolean checkStudentID(String studentID) {
        return studentIDs.contains(studentID);
    }

    /**
     * Get score by student ID
     */
    public static String getScore(String studentID) {
        int index = studentIDs.indexOf(studentID);
        return index != -1 ? scores[index] : "Student not found";
    }

    /**
     * Get student name by ID
     */
    public static String getName(String studentID) {
        int index = studentIDs.indexOf(studentID);
        return index != -1 ? studentNames.get(index) : "Unknown";
    }

    /**
     * Get all student IDs
     */
    public static ArrayList<String> getStudentIDs() {
        return studentIDs;
    }

    /**
     * Get scores array
     */
    public static String[] getScores() {
        return scores;
    }

    /**
     * Get all student names
     */
    public static ArrayList<String> getStudentNames() {
        return studentNames;
    }

    /**
     * NEW: Get students sorted by score (high to low)
     * @return ArrayList of student info arrays [ID, Name, Score]
     */
    public static ArrayList<String[]> getStudentsSortedByScore() {
        ArrayList<String[]> studentInfoList = new ArrayList<>();

        // Create composite info array for each student
        for (int i = 0; i < studentIDs.size(); i++) {
            String[] studentInfo = {
                    studentIDs.get(i),
                    studentNames.get(i),
                    scores[i]
            };
            studentInfoList.add(studentInfo);
        }

        // Sort using custom comparator for descending order
        Collections.sort(studentInfoList, new Comparator<String[]>() {
            @Override
            public int compare(String[] s1, String[] s2) {
                // Convert score strings to integers for comparison
                int score1 = Integer.parseInt(s1[2]);
                int score2 = Integer.parseInt(s2[2]);
                // Descending order: compare score2 with score1
                return score2 - score1;
            }
        });

        return studentInfoList;
    }
}
