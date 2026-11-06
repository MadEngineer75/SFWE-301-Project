package backend;

import java.util.ArrayList;

public class ScholarshipApplicationForm {
    private Student student;
    private String goalDescription = null;
    private ArrayList<String> achievements = new ArrayList<>();
    private Integer studentIncome = null;

    public ScholarshipApplicationForm(Student student) {
        this.student = student;
    }

    public String getGoalDescription() {
        return goalDescription;
    }

    public void setGoalDescription(String goalDescription) {
        this.goalDescription = goalDescription;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public ArrayList<String> getAchievements() {
        return achievements;
    }

    public void setAchievements(ArrayList<String> achievements) {
        this.achievements = achievements;
    }

    public Integer getStudentIncome() {
        return studentIncome;
    }

    public void setStudentIncome(Integer studentIncome) {
        this.studentIncome = studentIncome;
    }
}
