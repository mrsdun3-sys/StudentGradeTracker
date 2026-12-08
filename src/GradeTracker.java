import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    private final Scanner input = new Scanner(System.in);
    private final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        new GradeTracker().run();
    }

    private void run() {
        System.out.println("Student Grade Tracker");
        String teacherName = readRequired("Teacher name: ");

        do {
            String studentName = readRequired("\nStudent name: ");
            Student student = new Student(studentName);

            addGradesForStudent(student, teacherName);
            students.add(student);
        } while (readYesNo("Add another student? (y/n): "));

        printAllReports();
    }

    private void addGradesForStudent(Student student, String teacherName) {
        do {
            String subjectName = readRequired("Subject name: ");
            Subject subject = new Subject(subjectName, teacherName);
            boolean hasGrade = false;

            // Each subject needs at least one grade.
            while (true) {
                String category = readRequired("Grade category (or 'done'): ");

                if (category.equalsIgnoreCase("done")) {
                    if (hasGrade) {
                        break;
                    }

                    System.out.println("Enter at least one grade first.");
                    continue;
                }

                double score = readNumber("Score (0-100): ", true);
                double weight = readNumber(
                        "Weight (greater than 0, up to 100): ", false);

                subject.addGrade(new Grade(category, score, weight));
                hasGrade = true;
            }

            student.addSubject(subject);
        } while (readYesNo("Add another subject? (y/n): "));
    }

    private void printAllReports() {
        for (Student student : students) {
            student.printReport();
        }
    }

    private String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = input.nextLine().trim();

            if (!answer.isEmpty()) {
                return answer;
            }

            System.out.println("Please enter a value.");
        }
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            String answer = readRequired(prompt);

            if (answer.equalsIgnoreCase("y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println("Please enter y or n.");
        }
    }

    private double readNumber(String prompt, boolean allowZero) {
        while (true) {
            String answer = readRequired(prompt);

            try {
                double number = Double.parseDouble(answer);
                if (number >= 0 && number <= 100 && (allowZero || number > 0)) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // Show the same retry message for text and out-of-range numbers.
            }

            System.out.println("Enter a number in the range shown.");
        }
    }
}