import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

//1-198 done by hadeel 
//done by 3sam -----
// done by eman -----

public class GradingSystem{

    private Map<String, Student> students = new HashMap<>();
    private Map<String, Instructor> instructors = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();
    private List<Enrollment> enrollments = new ArrayList<>();

    public void printCourses(){
        int i=1;
        for( String code: courses.keySet()){
            System.out.println(i+" code: " +code +"Course Name: "+  courses.get(code));
            i++;
        }
    }


    public Map<String, Course> getCourses(){
        return courses;
    }

    public Map<String, Instructor> getInstructors(){
        return instructors;
    }
    public Course getCourse(String code) {
    return courses.get(code);
}


    public void addStudent(Person user,Student student){
        if(user.getRole() != Role.ADMINISTRATOR){
            System.out.println("Only an administrator can add students.");
            return;
        }
         if (students.containsKey(student.getId())) {
        System.out.println("A student with this ID already exists.");
        return;}
        students.put(student.getId(), student);
    }
        public void removeStudent(Person user,Student student){
        if(user.getRole() != Role.ADMINISTRATOR){
            System.out.println("Only an administrator can remove students.");
            return;
        }
         if (!students.containsKey(student.getId())) {
        System.out.println("A student with this ID does not exist.");
        return;}
        students.remove(student.getId(), student);
    }
public void editStudent(Person editor, Student student, String name, String email, String phone) {
    if ( editor.getRole() != Role.STUDENT ||!editor.getId().equals(student.getId())) {
        System.out.println("Only the student can edit his own information.");
        return;
    }
    if (name != null)  student.setName(name);
    if (email != null) student.setEmail(email);
    if (phone != null) student.setPhoneNum(phone);
}
    public void addInstructor(Person user,Instructor instructor){
        if(user.getRole() != Role.ADMINISTRATOR){
            System.out.println("Only an administrator can add instructors.");
            return;
        }
         if (instructors.containsKey(instructor.getId())) {
        System.out.println("An instructor with this ID already exists.");
        return;}
        instructors.put(instructor.getId(), instructor);
    }
    public void removeInstructor(Person user,Instructor instructor){
        if(user.getRole() != Role.ADMINISTRATOR){
            System.out.println("Only an administrator can remove instructors.");
            return;
        }
         if (!instructors.containsKey(instructor.getId())) {
        System.out.println("An instructor with this ID does not exist.");
        return;}
        instructors.remove(instructor.getId(), instructor);
    }
    public void editInstructor(Person editor, Instructor instructor, String name, String email, String phone) {
    if ( editor.getRole() != Role.INSTRUCTOR ||!editor.getId().equals(instructor.getId())) {
        System.out.println("Only the instructor can edit his own information.");
        return;
    }
    if (name != null)  instructor.setName(name);
    if (email != null) instructor.setEmail(email);
    if (phone != null) instructor.setPhoneNum(phone);
}

  public void addCourse(Person user,Course course){
        if(user.getRole() != Role.ADMINISTRATOR){
            System.out.println("Only an administrator can add courses.");
            return;
        }
         if (courses.containsKey(course.getCode())) {
        System.out.println("A course with this code already exists.");
        return;}
        courses.put(course.getCode(), course);
    }
    public void removeCourse(Person user,Course course){
        if(user.getRole() != Role.ADMINISTRATOR){
            System.out.println("Only an administrator can remove courses.");
            return;
        }
         if (!courses.containsKey(course.getCode())) {
        System.out.println("A course with this code does not exist.");
        return;}
        courses.remove(course.getCode(), course);
    }
   public void editCourse(Person editor, String courseCode, String title, int courseCreditHours) {
    if (editor == null || editor.getRole() != Role.ADMINISTRATOR) {
        System.out.println("Only the administrator can edit course information.");
        return;
    }
    Course course = courses.get(courseCode);      
    if (course == null) {
        System.out.println("A course with this code does not exist.");
        return;
    }
    if (title != null) course.setTitle(editor,title);
    if (courseCreditHours != 0) course.setCourseCreditHours(editor,courseCreditHours);
}

public void addInstructor(Person user, String instructorId, String courseCode) {
        if (user == null || user.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can assign instructors.");
            return;
        }
        Instructor instructor = instructors.get(instructorId);
        Course course = courses.get(courseCode);
        if (instructor == null || course == null) {
            System.out.println("Instructor or course not found.");
            return;
        }
        course.addInstructor(instructor);
    }

public void enrollStudent(Student student, Course course)
        {
        if(Deadlines.pastEnrollment()){
          throw new IllegalArgumentException("The Enrollment Deadline has passed");
        
        }
        if (!students.containsKey(student.getId())) {
        throw new StudentNotFoundException("Student is not found in the system.");
        }
        if (!courses.containsKey(course.getCode())) {
        throw new CourseNotFoundException("Course is not found in the system.");
    }
    if (Deadlines.pastEnrollment()) {
        throw new IllegalArgumentException("Too late for enrollment");
    }
    if (student.getRegisteredCourses().contains(course)) {
        }
     if (student.getRegisteredCourses().contains(course)) {
        System.out.println("Student is already registered in this course.");
        return;
        }
    if (courses == null) {System.out.println("Invalid course code!");}
     Enrollment e = new Enrollment(student, course);
     enrollments.add(e);
     student.registerCourse(course);
        course.addStudent(student);
}
private Enrollment findEnrollment(Student student, Course course) {
    for (Enrollment e : enrollments) {
        if (e.getStudent() == student && e.getCourse() == course) {
            return e;
        }
    }
    return null;
}
public void withdrawStudent(Student student, Course course) 
    throws StudentNotFoundException, CourseNotFoundException, IllegalArgumentException {
    if(Deadlines.pastWithdrawal()){
        throw new IllegalArgumentException("The Withdrawal Deadline has passed");

    }    
    if (!students.containsKey(student.getId())) {
        throw new StudentNotFoundException("Student is not found in the system.");
    }
    if (!courses.containsKey(course.getCode())) {
        throw new CourseNotFoundException("Course is not found in the system.");
    }
    if (Deadlines.pastWithdrawal()) {
        throw new IllegalArgumentException("Too late for withdrawal");
    }
    if (!student.getRegisteredCourses().contains(course)) {
        System.out.println("Student is not registered in this course.");
        return;
    }
     Enrollment e = findEnrollment(student, course);
    if (e != null) {
        enrollments.remove(e);
    }
    student.dropCourse(course);
    course.removeStudent((Person)student,student);
}

public void getCoursesInfo(Person user) {
    if(user.getRole() != Role.ADMINISTRATOR ){
        System.out.println("Only an administrator can view courses information.");
        return;
    }
    if (courses.isEmpty()) {
        System.out.println("There are no courses in the system.");
        return;
    }
    ArrayList<Course> list = new ArrayList<>(courses.values());
    for (int i = 0; i < list.size(); i++) {
    Course c = list.get(i);
    c.displayInfo(); }
   
    }


        public void recordMark(Person user, Student student, Course course, double mark)
        {
            
        if (user == null || user.getRole() != Role.INSTRUCTOR) {
            System.out.println("Only an instructor can set grades.");
            return;
        }
        if (course.getInstructors() == null || course.getInstructors().isEmpty() || !course.getInstructors().contains(user)) {
            System.out.println("You can only set grades for your own courses.");
            return;
        }
        if (!student.getRegisteredCourses().contains(course)) {
            System.out.println("Student is not registered in this course.");
            return;
        }
        if (mark < 0 || mark > 100) {
            throw new InvalidMarkException("Mark must be between 0 and 100.");
        }
        student.setCourseGrade(course, mark);  
        course.setCourseGrade(user, student, mark);   }

    public void recordMark(Person user, Student student, Course course,
    String assessmentName, double weightage, double score, AssessmentType type) {
    if (!(user instanceof Instructor)) {
        System.out.println("Only an instructor can set grades.");
        return;
    }
    Instructor instructor = (Instructor) user;
    if (instructor.getAcademicTitle() != AcademicTitle.PROFESSOR) {
        System.out.println("Only a professor can set grades.");
        return;
    }
    if (!course.getInstructors().contains(instructor)) {
        System.out.println("You can only set grades for your own courses.");
        return;
    }
    Enrollment e = findEnrollment(student, course);
    if (e == null) {
        System.out.println("Student is not registered in this course.");
        return;
    }
    e.addMark(assessmentName, weightage, score, type);
    double total = e.calculateGrade();
    student.setCourseGrade(course, total);
    course.setCourseGrade(user, student, total);
}

public double calculateGPA(Student student) {
    double sum = 0;
int hours = 0;
for (Enrollment e : enrollments) {
    if (e.getStudent() == student && !e.getMarks().isEmpty()) {
        int h = e.getCourse().getCourseCreditHours();
          sum = sum + gradePoints(e.getLetterGrade()) * h;
        hours = hours + h;
    }
}
double gpa = 0;
if (hours > 0) {
    gpa = sum / hours;
}
    student.setGpa(gpa);
    return gpa;
}
private double gradePoints(Grade g) {
    switch (g) {
        case A_PLUS:  return 4.0;
        case A:       return 4.0;
        case A_MINUS: return 3.7;
        case B_PLUS:  return 3.3;
        case B:       return 3.0;
        case B_MINUS: return 2.7;
        case C_PLUS:  return 2.3;
        case C:       return 2.0;
        case C_MINUS: return 1.7;
        case D_PLUS:  return 1.3;
        case D:       return 1.0;
        default:      return 0.0;   // F
    }
}
    public void getStudentTranscript(String studentId) {
    if (studentId == null || studentId.equals("")) {
        System.out.println("Please enter a valid student ID.");
        return;
    }

    Student student = students.get(studentId);
    if (student == null) {
        System.out.println("Student not found.");
        return;
    }

    System.out.println("Transcript for student ID: " + studentId);
    boolean foundAnyCourse = false;

    for (Enrollment e : enrollments) {
        if (e.getStudent() != student) {
            continue;
        }

        foundAnyCourse = true;
        System.out.print("Course: " + e.getCourseCode() + " | Grade: ");
        if (e.getMarks().isEmpty()) {
            System.out.println("No grade yet");
        } else {
            System.out.println(e.calculateGrade() + " (" + e.getLetterGrade() + ")");
            for (Assessment a : e.getMarks()) {
                System.out.println("   " + a.getAssessmentName() + " (" + a.getAssessmentType() + "): "
                        + a.getStudentMark() + "/" + a.getWeightage());
            }
        }
    }

    if (!foundAnyCourse) {
        System.out.println("This student is not enrolled in any course.");
    }
}
    public void getCourseStatistics(String courseCode) {
    if (courseCode == null || courseCode.equals("")) {
        System.out.println("Please enter a valid course code.");
        return;
    }

    Course course = courses.get(courseCode);
    if (course == null) {
        System.out.println("Course not found.");
        return;
    }

    double sum = 0;
    int count = 0;
    int passed = 0;
    double highest = 0;
    double lowest = 100;
    boolean firstGrade = true;
    int[] distribution = new int[Grade.values().length];

    for (Enrollment e : enrollments) {
        if (e.getCourse() != course || e.getMarks().isEmpty()) {
            continue;
        }

        double mark = e.calculateGrade();
        sum = sum + mark;
        count = count + 1;

        if (firstGrade) {
            highest = mark;
            lowest = mark;
            firstGrade = false;
        } else {
            if (mark > highest) {
                highest = mark;
            }
            if (mark < lowest) {
                lowest = mark;
            }
        }

        if (mark >= 50) {
            passed = passed + 1;
        }

        distribution[e.getLetterGrade().ordinal()]++;
    }

    if (count == 0) {
        System.out.println("No valid grades in this course.");
        return;
    }

    double average = sum / count;
    double passRate = (passed * 100.0) / count;

    System.out.println("Course Code: " + course.getCode());
    System.out.println("Average: " + average);
    System.out.println("Highest: " + highest);
    System.out.println("Lowest: " + lowest);
    System.out.println("Pass Rate: " + passRate + "%");
    System.out.println("Grade Distribution:");
    for (Grade g : Grade.values()) {
        if (distribution[g.ordinal()] > 0) {
            System.out.println("   " + g + ": " + distribution[g.ordinal()]);
        }
    }
}
public List<Student> getStudentsAtRisk() {
    Set<Student> atRiskSet = new HashSet<>();
    for (Enrollment e : enrollments) {
        if (!e.getMarks().isEmpty() && e.calculateGrade() <= 50) {
            atRiskSet.add(e.getStudent());
        }
    }
    return new ArrayList<>(atRiskSet);
}
public List<Student> getTopStudents(String courseCode, int n) {
    Course targetCourse = courses.get(courseCode);
    if (targetCourse == null) {
        throw new CourseNotFoundException("Course with code " + courseCode + " not found.");
    }

    List<Enrollment> list = new ArrayList<>();
    for (Enrollment e : enrollments) {
        if (e.getCourse() == targetCourse && !e.getMarks().isEmpty()) {
            list.add(e);
        }
    }

    for (int i = 0; i < list.size() - 1; i++) {
        for (int j = 0; j < list.size() - i - 1; j++) {
            if (list.get(j).calculateGrade() < list.get(j + 1).calculateGrade()) {
                Enrollment temp = list.get(j);
                list.set(j, list.get(j + 1));
                list.set(j + 1, temp);
            }
        }
    }

    List<Student> topStudents = new ArrayList<>();
    int limit = Math.min(n, list.size());
    for (int i = 0; i < limit; i++) {
        topStudents.add(list.get(i).getStudent());
    }

    return topStudents;
}
}
// done 