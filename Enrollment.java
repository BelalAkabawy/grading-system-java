// still working on this file
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Enrollment {

    private final Student student;
    private final Course course;
    private final LocalDate enrollmentDate;
    private final ArrayList<Assessment> marks;
    public Enrollment(Student student, Course course) {
        this(student, course, LocalDate.now());
    }

    public Enrollment(Student student, Course course, LocalDate enrollmentDate) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("Student and Course must not be null.");
        }
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
        this.marks = new ArrayList<>();
    }
    public Student getStudent() {
        return student;
    }
    public Grade getLetterGrade() {
    return Mark.toGrade(calculateGrade());
}

    public Course getCourse() {
        return course;
    }

    public String getStudentID() {
        return student.getId();
    }

    public String getCourseCode() {
        return course.getCode();
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    
    public List<Assessment> getMarks() {
        return Collections.unmodifiableList(marks);
    }

   

   public void addMark(Assessment assessment) throws InvalidMarkException {
    if (assessment == null) {
        throw new InvalidMarkException("Mark must not be null.");
    }
    validate(assessment.getStudentMark(), assessment.getWeightage());

    for (int i = 0; i < marks.size(); i++) {
        if (marks.get(i).getAssessmentName().equals(assessment.getAssessmentName())) {
            marks.remove(i);
            break;
        }
    }
    marks.add(assessment);
    }
    public void addMark(String name, double weightage, double score, AssessmentType type) throws InvalidMarkException {
    addMark(new Assessment(name, weightage, score, type));
     }
    private void validate(double score, double weightage) throws InvalidMarkException {
    if (score < 0 || score > weightage) {
        throw new InvalidMarkException("Mark must be between 0 and " + weightage + ", got " + score);
    }
}

    public double calculateGrade() {
    double total = 0;
    for (Assessment a : marks) {
        total += a.getStudentMark();
    }
    return total;
}

    public double getGrade() {
        return calculateGrade();
    }

    
    public boolean canWithdraw(int allowedDays) {
        return !LocalDate.now().isAfter(enrollmentDate.plusDays(allowedDays));
    }

    @Override
    public String toString() {
        return String.format("Enrollment[student=%s, course=%s, grade=%.2f]",
                getStudentID(), getCourseCode(), calculateGrade());
    }
}
