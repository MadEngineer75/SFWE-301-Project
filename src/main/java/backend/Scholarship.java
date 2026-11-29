package backend;

import java.time.LocalDate;

public class Scholarship {
    private String scholarshipName = "";
    private String scholarshipAward  = "0";
    private String scholarshipDescription = "";
    private String organizationName = "";

    private LocalDate applicationStartDate = null;
    private LocalDate applicationEndDate  = null;
    private boolean scholarshipOpen = false;

    public Scholarship(String scholarshipName, String scholarshipAward, String scholarshipDescription, String organizationName) {
        this.scholarshipName = scholarshipName;
        this.scholarshipAward = scholarshipAward;
        this.scholarshipDescription = scholarshipDescription;
        this.organizationName = organizationName;
    }

    public Scholarship(String scholarshipName, String scholarshipAward) {
        this.scholarshipName = scholarshipName;
        this.scholarshipAward = scholarshipAward;
    }

    public Scholarship(String scholarshipName) {
        this.scholarshipName = scholarshipName;
    }

    public Scholarship(String scholarshipName, String scholarshipAward,  String scholarshipDescription,  String organizationName,  LocalDate applicationStartDate, LocalDate applicationEndDate) {
        this.scholarshipName = scholarshipName;
        this.scholarshipAward = scholarshipAward;
        this.scholarshipDescription = scholarshipDescription;
        this.organizationName = organizationName;
        this.applicationStartDate = applicationStartDate;
        this.applicationEndDate = applicationEndDate;

        LocalDate now = LocalDate.now();

        if (applicationStartDate.isBefore(now) && applicationEndDate.isAfter(now)) {
            this.scholarshipOpen = true;
        }
    }

    public String getScholarshipName() {
        return scholarshipName;
    }

    public void setScholarshipName(String scholarshipName) {
        this.scholarshipName = scholarshipName;
    }

    public String getScholarshipAward() {
        return scholarshipAward;
    }

    public void setScholarshipAward(String scholarshipAward) {
        this.scholarshipAward = scholarshipAward;
    }

    public String getScholarshipDescription() {
        return scholarshipDescription;
    }

    public void setScholarshipDescription(String scholarshipDescription) {
        this.scholarshipDescription = scholarshipDescription;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public LocalDate getApplicationStartDate() {
        return applicationStartDate;
    }

    public void setApplicationStartDate(LocalDate applicationStartDate) {
        this.applicationStartDate = applicationStartDate;

        if (applicationEndDate != null) {
            LocalDate now = LocalDate.now();

            if (applicationStartDate.isBefore(now) && applicationEndDate.isAfter(now)) {
                this.scholarshipOpen = true;
            }
        }
    }

    public LocalDate getApplicationEndDate() {
        return applicationEndDate;
    }

    public void setApplicationEndDate(LocalDate applicationEndDate) {
        this.applicationEndDate = applicationEndDate;

        if (applicationStartDate != null) {
            LocalDate now = LocalDate.now();
            if (now.isBefore(applicationEndDate) && now.isAfter(applicationStartDate)) {
                this.scholarshipOpen = true;
            }
        }
    }

    public String isScholarshipOpoen() {
        if (scholarshipOpen) {
            return "Open";
        }

        return "Closed";
    }

    public void setScholarshipOpoen(boolean scholarshipOpoen) {
        this.scholarshipOpen = scholarshipOpoen;
    }
}
