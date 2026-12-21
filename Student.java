
//done by Hadeel 

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Student extends Person {
    final static Role role = Role.STUDENT;
    private double gpa;
    private ArrayList<Course> registeredCourses = new ArrayList<>();
    private Map<Course, Double> coursesGrades = new HashMap<>();
    

    
    public Student(String id, String name, String email, String phone) {
        super(id, name, phone, email, role);
        if (id == null || name == null) {
            throw new IllegalArgumentException ("Student information is not complete. Please provide id and name.");
        } else if (email == null || phone == null) {
            System.out.println("Warning: missing email or phone information");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public ArrayList<Course> getRegisteredCourses() {
        return registeredCourses;
    }

    public Map<Course, Double> getCourseGrades() {
        return coursesGrades;
    }

    public Double getCourseGrade(Course course) {
        return coursesGrades.get(course);
    }

   private GradingSystem owner;

public void registerWith(GradingSystem gs) {
    if (owner == null) owner = gs;
}
public void setCourseGrade( Course course, double grade) {

    coursesGrades.put(course, grade);
}

    public void registerCourse(Course course){
      if(Deadlines.pastEnrollment())  {
          throw new IllegalArgumentException("The Enrollment Deadline has passed");
     }
        if (!registeredCourses.contains(course)) {
            registeredCourses.add(course);

        }
        else {
            System.out.println("Student is already registered for this course.");
        }
    
    }



    public void dropCourse(Course course) {
        if(Deadlines.pastWithdrawal()) {
            throw new IllegalArgumentException("The Withdrawal Deadline has passed");
        }
        if (registeredCourses.contains(course)) {
            registeredCourses.remove(course);
            coursesGrades.remove(course);
        }
    
    }



    @Override
    public Role getRole() {
        return Role.STUDENT;
    }
}
//done