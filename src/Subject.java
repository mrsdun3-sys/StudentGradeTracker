import java.util.ArrayList;

public class Subject {
    private final String subjectName;
    private final String teacherName;
    private final ArrayList<Grade> grades = new ArrayList<>();

    public Subject(String subjectName, String teacherName) {
        this.subjectName = subjectName;
        this.teacherName = teacherName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void addGrade(Grade grade) {
        grades.add(grade);
    }

    public double getWeightedAverage() {
        double weightedTotal = 0;
        double totalWeight = 0;

        for (Grade grade : grades) {
            weightedTotal += grade.getScore() * grade.getWeight();
            totalWeight += grade.getWeight();
        }

        if (totalWeight == 0) {
            return 0;
        }

        return weightedTotal / totalWeight;
    }
}