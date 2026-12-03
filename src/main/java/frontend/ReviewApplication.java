package frontend;

import java.util.ArrayList;
import java.util.List;
import java.io.File;

public class ReviewApplication {

    private List<File> supportingDocuments = new ArrayList<>();

    public void setSupportingDocuments(List<File> documents) {
        supportingDocuments = new ArrayList<>(documents);
    }

    public List<File> getSupportingDocuments() {
        return new ArrayList<>(supportingDocuments);
    }

    private String studentName;
    private String studentId;
    private String major;
    private String scholarshipName;
    private String essay;
    private String status;
    private String deadline;
    private String comments;

    private Integer score;

    public ReviewApplication(String studentName, String studentId,
                             String major, String scholarshipName,
                             String essay, String status,
                             String deadline, Integer score) {

        this.studentName = studentName; this.studentId = studentId;
        this.major = major; this.scholarshipName = scholarshipName;
        this.essay = essay; this.status = status;
        this.deadline = deadline; this.score = score; this.comments = "";
    }
    //ALl of the get functions
    public String getStudentName() {
        return studentName;
    }
    public String getStudentId() {
        return studentId;
    }
    public String getMajor() {
        return major;
    }
    public String getScholarshipName() {
        return scholarshipName;
    }
    public String getEssay() {
        return essay;
    }
    public String getStatus() {
        return status;
    }
    public String getDeadline() {
        return deadline;
    }
    public Integer getScore() {
        return score;
    }
    public String getComments() {
        return comments;
    }

    //all of the set functions
    public void setScore(Integer score) {
        this.score = score;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }

    public String toString() {
        return scholarshipName + " - " + studentName;
    }

    // Sample applications used for the front-end tests
    public static List<ReviewApplication> testApplications() {
        List<ReviewApplication> applications = new ArrayList<>();

        applications.add(new ReviewApplication(
                "Lebron James",
                "232323",
                "Software Engineering",
                "Engineering Scholarship",
                "This is my essay for the test Engineering Scholarship",
                "Submitted",
                "November 1, 2027",
                null
        ));

        applications.add(new ReviewApplication(
                "Lebron James",
                "232323",
                "Chemical Engineering",
                "Overall Scholarship",
                "I am Lebron James and want a scholarship. Just a kid from Akron",
                "Under Review",
                "March 23, 2027",
                3
        ));

        return applications;
    }
}

