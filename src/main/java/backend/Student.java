package backend;

public class Student extends Person{
    private Integer studentID = null;
    private String netID = null;
    private String major = null;
    private String minor = null;

    public Student(String pName, Integer studentID) {
        super(pName);
        this.studentID = studentID;
    }

    public Student(String pName, Integer studentID, String netID, String major, String minor) {
        super(pName);
        this.studentID = studentID;
        this.netID = netID;
        this.major = major;
        this.minor = minor;
    }

    public Student(String pName, Integer studentID, String netID){
        super(pName);
        this.studentID = studentID;
        this.netID = netID;
    }

    public Student(String pName, Integer studentID, String netID, String major) {
        super(pName);
        this.studentID = studentID;
        this.netID = netID;
        this.major = major;
    }

    public Student(String pName, String username, String password, Integer studentID, String netID, String major) {
        super(pName, username, password);
        this.studentID = studentID;
        this.netID = netID;
        this.major = major;
    }

    public Integer getStudentID() {
        return studentID;
    }

    public void setStudentID(Integer studentID) {
        this.studentID = studentID;
    }

    public String getNetID() {
        return netID;
    }

    public void setNetID(String netID) {
        this.netID = netID;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getMinor() {
        return minor;
    }

    public void setMinor(String minor) {
        this.minor = minor;
    }
}
