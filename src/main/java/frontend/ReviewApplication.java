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
    public void setStatus(String status) {
        this.status = status;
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
                "Jordan Rivera",
                "10000001",
                "Software Engineering",
                "Engineering Student Success Award",
                "I helped build a soil moisture monitor for our campus garden. "
                        + "I wrote the code that reads the sensor and tested it in wet and dry soil.",
                "Submitted",
                "See scholarship listing",
                null
        ));

        ReviewApplication reviewedApplication = new ReviewApplication(
                "Jordan Rivera",
                "10000001",
                "Software Engineering",
                "First-Generation Engineering Award",
                "I helped build a website that connects first-year students with peer mentors.",
                "Under Review",
                "See scholarship listing",
                3
        );

        reviewedApplication.setComments(
                "Clear project idea. I’d like to hear more about the applicant’s role."
        );
        applications.add(reviewedApplication);

        return applications;
    }
}

