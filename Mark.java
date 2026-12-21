import java.util.ArrayList;
public class Mark {
    private final Student student;
    private final Course course;
    private double totalmark;
    private ArrayList<Assessment> marks;
    private Grade grade;

    public Mark(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.marks=new ArrayList<>();
     
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public void addAssesment(Assessment assessment){
        marks.add(assessment);
    }

    public void getTotalMark(ArrayList<Assessment> marks) {
        double sum=0;
            for(Assessment assessment:marks){
             sum+=assessment.getStudentMark();
            }
        this.totalmark=sum;
        }

    // public void setStudentGrade(Student student, double grade) {
    //     studentGrades.put(student, grade);
    // }

    // public Double getStudentGrade(Student student) {
    //     return studentGrades.get(student);
    // }

    public void setGrade(double total){
            if(total>=97) this.grade=Grade.A_PLUS;
            else if(total>=93) this.grade=Grade.A;
            else if(total>=89) this.grade=Grade.A_MINUS;
            else if(total>=84) this.grade=Grade.B_PLUS;
            else if(total>=80) this.grade=Grade.B;
            else if(total>=76) this.grade=Grade.B_MINUS;
            else if(total>=73) this.grade=Grade.C_PLUS;
            else if(total>=70) this.grade=Grade.C;
            else if(total>=67) this.grade=Grade.C_MINUS;
            else if(total>=64) this.grade=Grade.D_PLUS;
            else if(total>=60) this.grade=Grade.D;
            else this.grade=Grade.F;
            //yippiieeeeee ^-^   :D  yahooooo  (⁠≧⁠▽⁠≦⁠)
    }
    public static Grade toGrade(double total) {
    if (total >= 97) return Grade.A_PLUS;
    else if (total >= 93) return Grade.A;
    else if (total >= 89) return Grade.A_MINUS;
    else if (total >= 84) return Grade.B_PLUS;
    else if (total >= 80) return Grade.B;
    else if (total >= 76) return Grade.B_MINUS;
    else if (total >= 73) return Grade.C_PLUS;
    else if (total >= 70) return Grade.C;
    else if (total >= 67) return Grade.C_MINUS;
    else if (total >= 64) return Grade.D_PLUS;
    else if (total >= 60) return Grade.D;
    else return Grade.F;
}
}

/*
97A+
93A
89A-
84B+
80B
76B-
73C+
70C
67C-
64D+
60D
F
*/
//done