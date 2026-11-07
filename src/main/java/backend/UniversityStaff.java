package backend;

public class UniversityStaff extends Person {
    private Integer staffID = null;

    UniversityStaff(String name) {
        super(name);
    }

    UniversityStaff(String name, int staffID) {
        super(name);
        this.staffID = staffID;
    }

    UniversityStaff(String name, String username, String password, Integer staffID) {
        super(name, username, password);
        this.staffID = staffID;
    }

    public Integer getStaffID() {
        return staffID;
    }

    public void setStaffID(Integer staffID) {
        this.staffID = staffID;
    }
}
