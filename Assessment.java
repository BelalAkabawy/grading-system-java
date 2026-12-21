public class Assessment {
    private String assessmentName;
    private double weightage;
    private double stuMark;
   private AssessmentType assessmentType;

    public Assessment(String assessmentName, double weightage, double stuMark, AssessmentType assessmentType) {
       this.assessmentName = assessmentName;
        this.weightage = weightage;
        this.stuMark = stuMark;
        this.assessmentType = assessmentType;
        if (weightage <= 0) throw new InvalidMarkException("Weightage must be greater than 0");
        if (stuMark < 0 || stuMark > weightage) throw new InvalidMarkException("Mark must be between 0 and " + weightage);
    }
    public String getAssessmentName() {
        return assessmentName;
    }

    public double getWeightage() {
        return weightage;
    }

    public double getStudentMark() {
        return stuMark;
    }
    public AssessmentType getAssessmentType() {
        return assessmentType;
    }
  
}
//done