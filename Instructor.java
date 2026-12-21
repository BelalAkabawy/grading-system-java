import java.util.ArrayList;

public class Instructor extends Person {
    private String department;
    private AcademicTitle academicTitle;
    private ArrayList<Course> coursesTaught = new ArrayList<>();

    public Instructor(String id, String name, String phoneNum, String email, Role role, String department, AcademicTitle academicTitle) {
        super(id, name, phoneNum, email, role);
        this.department = department;
        this.academicTitle = academicTitle;
        
    }

    public ArrayList<Course> getCoursesTaught() {
        return coursesTaught;
    }
    public void getGradeStats(GradingSystem system, String courseCode){
        system.getCourseStatistics(courseCode);
    }
    @Override
public Role getRole() {
    return Role.INSTRUCTOR;
}
public AcademicTitle getAcademicTitle() {
    return academicTitle;
}
public String getDepartment() {
    return department;
}

@Override
public String toString() {
    return id + " | " + name + " (" + academicTitle + ")";
}
}
//done