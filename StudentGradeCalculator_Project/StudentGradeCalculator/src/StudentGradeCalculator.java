import java.util.Scanner;

/**
 * DecodeLabs - Java Programming, Project 2: Student Grade Calculator
 *
 * Follows the Input -> Process -> Output (IPO) model:
 *   Input   : Scanner reads marks safely (no buffer trap, validated 0-100)
 *   Process : accumulator loop, type-cast average, grade logic ladder
 *   Output  : formatted report with printf
 */
public class StudentGradeCalculator {

    private static final int MAX_MARK = 100;
    private static final double PASS_PERCENTAGE = 40.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== STUDENT GRADE CALCULATOR ===");

        // ---------- PHASE I: INPUT ----------
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            name = "Student";
        }

        int numSubjects = readInt(sc, "Enter number of subjects: ", 1, 100);

        // ---------- PHASE II: PROCESS (Gear 1 - Accumulator Loop) ----------
        int totalMarks = 0;
        int[] marks = new int[numSubjects];

        for (int i = 0; i < numSubjects; i++) {
            marks[i] = readInt(sc, "Enter marks for subject " + (i + 1) + " (0-" + MAX_MARK + "): ", 0, MAX_MARK);
            totalMarks += marks[i];
        }

        // ---------- Gear 2 - Math with explicit type casting ----------
        // (double) cast prevents integer-division truncation (e.g. 85.5 -> 85.0)
        double average = (double) totalMarks / numSubjects;
        // Each subject is out of 100, so average marks == average percentage.
        double percentage = average * 100.0 / MAX_MARK;

        // ---------- Gear 3 - Logic Ladder (strictest condition first) ----------
        String grade = assignGrade(percentage);
        String result = percentage >= PASS_PERCENTAGE ? "PASS" : "FAIL";

        // ---------- PHASE III: OUTPUT ----------
        System.out.println();
        System.out.println("========== REPORT CARD ==========");
        System.out.printf("Student Name   : %s%n", name);
        System.out.println("---------------------------------");
        for (int i = 0; i < numSubjects; i++) {
            System.out.printf("Subject %-3d    : %3d / %d%n", (i + 1), marks[i], MAX_MARK);
        }
        System.out.println("---------------------------------");
        System.out.printf("Total Marks    : %d / %d%n", totalMarks, numSubjects * MAX_MARK);
        System.out.printf("Average        : %.2f%%%n", percentage);
        System.out.printf("Grade          : %s%n", grade);
        System.out.printf("Result         : %s%n", result);
        System.out.println("=================================");

        sc.close();
    }

    /** Logic ladder: check the strictest condition first. */
    private static String assignGrade(double percentage) {
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 70) {
            return "C";
        } else if (percentage >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Defensive input: reads a whole line and parses it (avoids the Scanner
     * buffer trap), rejects non-numbers and out-of-range values, and re-prompts.
     */
    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("  Invalid: value must be between " + min + " and " + max + ". Try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("  Invalid: please enter a whole number. Try again.");
            }
        }
    }
}
