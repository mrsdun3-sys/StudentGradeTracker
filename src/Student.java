import java.util.ArrayList;

public class Student {
    private final String name;
    private final ArrayList<Subject> subjects = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    private double getOverallAverage() {
        if (subjects.isEmpty()) {
            return 0;
        }

        // Each subject counts equally toward the overall average.
        double total = 0;

        for (Subject subject : subjects) {
            total += subject.getWeightedAverage();
        }

        return total / subjects.size();
    }

    public String getLetterGrade() {
        double average = getOverallAverage();

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public double getGPA() {
        double average = getOverallAverage();

        if (average >= 90) {
            return 4.0;
        } else if (average >= 80) {
            return 3.0;
        } else if (average >= 70) {
            return 2.0;
        } else if (average >= 60) {
            return 1.0;
        } else {
            return 0.0;
        }
    }

    public void printReport() {
        System.out.println();
        System.out.println("Grade report for " + name);

        for (Subject subject : subjects) {
            System.out.println(subject.getSubjectName()
                    + " (" + subject.getTeacherName() + "): "
                    + subject.getWeightedAverage() + "%");
        }

        System.out.println("Overall average: " + getOverallAverage() + "%");
        System.out.println("Letter grade: " + getLetterGrade());
        System.out.println("GPA: " + getGPA());
    }
}