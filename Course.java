
//done by 3sam 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Course {
    final private String courseCode;
    private String title;
    private int courseCreditHours;
    private Map<Student, Double> enrolledStudents;
    //private String courseInstructor;
    private ArrayList<Instructor> courseInstructors= new ArrayList<>();
   
    private ArrayList<Assessment> assessmentPlan = new ArrayList<>();

public void addPlannedAssessment(String assessmentName, double weightage, AssessmentType assessmentType) {
    assessmentPlan.add(new Assessment(assessmentName, weightage, 0, assessmentType));
}

public ArrayList<Assessment> getAssessmentPlan() {
    return assessmentPlan;
}

public double getPlannedWeightage() {
    double total = 0;
    for (Assessment a : assessmentPlan) { total += a.getWeightage();}
    return total;
}

public boolean hasRequiredAssessments() {
    boolean hasExam = false;
    boolean hasAssignment = false;
    boolean hasProject = false;
    for (Assessment a : assessmentPlan) {
        if (a.getAssessmentType() == AssessmentType.EXAM) hasExam = true;
        if (a.getAssessmentType() == AssessmentType.ASSIGNMENT) hasAssignment = true;
        if (a.getAssessmentType() == AssessmentType.PROJECT) hasProject = true;
    }
    return hasExam && hasAssignment && hasProject && getPlannedWeightage() == 100;
}
    public Course(String courseCode, String title, int courseCreditHours) {
        this.courseCode = courseCode;
        this.title = title;
        this.courseCreditHours = courseCreditHours;
        //this.courseInstructor = courseInstructor;
        this.enrolledStudents = new HashMap<>();
        this.courseInstructors= new ArrayList<>();
        //gradingSystem.
    }
   /*public void setCourseCode(Person person, String courseCode) { 
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can change the course code.");
            return;
        }
        this.courseCode = courseCode;
    }*/
public void setTitle(Person person, String title ){
    
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can change the course title.");
            return;
        }
        this.title = title;
    }

    public void setCourseCreditHours(Person person, int courseCreditHours) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can change credit hours.");
            return;
        }
        this.courseCreditHours = courseCreditHours;
    }

    public void addInstructor(Person person, Instructor instructor) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can assign an instructor.");
            return;
        }
        if (instructor != null && !courseInstructors.contains(instructor)) {
            courseInstructors.add(instructor);
        }
        if (instructor != null && !instructor.getCoursesTaught().contains(this)) {
            instructor.getCoursesTaught().add(this);
        }
        //this.courseInstructor = instructor.getName();
    }

    public void addInstructor(Instructor instructor) {
        if (instructor != null && !courseInstructors.contains(instructor)) {
            courseInstructors.add(instructor);
        }
        if (instructor != null && !instructor.getCoursesTaught().contains(this)) {
            instructor.getCoursesTaught().add(this);
        }
        //this.courseInstructor = instructor.getName();
    }

    public void removeInstructor(Person person, Instructor instructor) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can remove an instructor from the course.");
            return;
        }
        courseInstructors.remove(instructor);
    }

   /*  public void addStudent(Person person, Student student) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can add students.");
            return;
        }
        enrolledStudents.put(student, 0.0);
    }*/
    public void addStudent(Student student) {
    enrolledStudents.put(student, 0.0);
}

    public void removeStudent(Person person, Student student) {
        if (person == null || person.getRole() == Role.INSTRUCTOR ) {
            System.out.println("Only an administrator or a student can remove students.");
            return;
        }
        enrolledStudents.remove(student);
    }

    public void setCourseGrade(Person person, Student student, double grade) {
        if (person == null || person.getRole() != Role.INSTRUCTOR) {
            System.out.println("Only an instructor can set grades.");
            return;
        }
        enrolledStudents.put(student, grade);
    }

    public String getCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCourseCreditHours() {
        return courseCreditHours;
    }

    public Map<Student, Double> getEnrolledStudents() {
        return enrolledStudents;
    }

    public ArrayList<Instructor> getInstructors() {
        //return courseInstructor;
        return this.courseInstructors;
    }
    public void displayInfo() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Title: " + title);
        System.out.println("Credit Hours: " + courseCreditHours);
        System.out.println();
        //System.out.println("Instructor: " + courseInstructor);
        System.out.println("Enrolled Students:" + enrolledStudents.size());
        System.out.println("Instructors: " + this.courseInstructors);
    }

    @Override
    public String toString() {
        return courseCode + " | " + title;
    }
}
//done