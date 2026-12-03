package backend;

import java.util.ArrayList;
import java.io.Serializable;

// serializable used to facilitate persistent storage- tells the JVM the object can be streamed into bytes
// thus able to be stored as a file or all the other things one may need to do with a stream of bytes

public class ApplicationFormDefinition implements Serializable {

    private String formName;
    private String scholarshipName;
    private String essayQuestion;
    private ArrayList<String> requiredDocuments;
    private static final long serialVersionUID = 1L; //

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
    // gives the drop down menu proper scholarship names
    @Override
    public String toString() {
        return formName + " - " + scholarshipName;
    }

}