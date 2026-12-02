package backend;

import java.util.ArrayList;

public class ApplicationFormDefinition {

    private String formName;
    private String scholarshipName;
    private String essayQuestion;
    private ArrayList<String> requiredDocuments;

    // constructor for the form
    public ApplicationFormDefinition(String formName, String scholarshipName, String essayQuestion, ArrayList<String> requiredDocuments) {
        this.formName = formName;
        this.scholarshipName = scholarshipName;
        this.essayQuestion = essayQuestion;
        this.requiredDocuments = new ArrayList<>(requiredDocuments);
    }

    //four getters and corresponding setters for each field the admin must fill out
    public String getFormName() {
        return formName;
    }
    public void setFormName(String formName) {
        this.formName = formName;
    }

    public String getScholarshipName() {
        return scholarshipName;
    }
    public void setScholarshipName(String scholarshipName) {
        this.scholarshipName = scholarshipName;
    }

    public String getEssayQuestion() {
        return essayQuestion;
    }
    public void setEssayQuestion(String essayQuestion) {
        this.essayQuestion = essayQuestion;
    }

    public ArrayList<String> getRequiredDocuments() {
        return new ArrayList<>(requiredDocuments);
    }
    public void setRequiredDocuments(ArrayList<String> requiredDocuments) {
        this.requiredDocuments = new ArrayList<>(requiredDocuments);
    }
}