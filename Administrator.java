

//done by eman
import java.util.ArrayList;
import java.util.Map;

public class Administrator extends Person {
    public Administrator(String id, String name, String phoneNum, String email, Role role){
        super(id, name, phoneNum, email, role);}

        public void setInstructor(Course course, Instructor instructor){
    course.addInstructor(this, instructor);
    }
    

    public ArrayList<Instructor> courseInstructors(Course course){
    return course.getInstructors();
    }
    public void addCourse(Map<String, Course> courses, Course course){
    courses.put(course.getCode(),course);
    }

    public void deleteCourse(Map<String, Course> courses, Course course){
    courses.remove(course.getCode(),course);
    }
        @Override
    public Role getRole(){
    return Role.ADMINISTRATOR;
    }
}
//done