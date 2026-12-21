import java.time.LocalDate;
public class Deadlines {
    private static LocalDate withdrawalDeadline = LocalDate.of(2026, 12, 23);//غيروا دي براحتكم حطيت تواريخ قسمنا كبداية بس
    private static LocalDate enrollmentDeadline = LocalDate.of(2026, 12, 22); // زي اللي فوق
    private static final LocalDate Today = LocalDate.now();
    //اه ممكن نخليها متغيرة يعني نخلي زمن بداية الترم سنة 27 يبقا الشهر و اليوم متغيرات و نخلي معاد التسجيل و السحب يساووا المتغيرات دي زائد 3 شهور و 15 يوم مثلا
    //if today is the last day it doesnt do anything special

    public static LocalDate getEnrollmentDeadline() {
        return enrollmentDeadline;
    }

    public static LocalDate getWithdrawalDeadline() {
        return withdrawalDeadline;
    }

    public static void setEnrollmentDeadline(int year, int month ,int day) {
        enrollmentDeadline= LocalDate.of(year, month, day);
    }

    public static void setWithdrawalDeadline(int year, int month ,int day) {
        withdrawalDeadline= LocalDate.of(year, month, day);
    }

    public static LocalDate todaysDate() {
        return Today;
    }

    public static boolean pastWithdrawal(){
        return (Deadlines.Today.compareTo(Deadlines.withdrawalDeadline)>0) ; //Today.compareTo(withdrawalDeadline) this is withdraw minus today if positive then its past the date
    }
    public static boolean pastEnrollment(){
        return (Deadlines.Today.compareTo(Deadlines.enrollmentDeadline)>0); //Today.compareTo(enrollmentDeadline) this is today minus enroll if positive then its past the date
    }

    public static void Example_code_for_withdrawal(){ //copy paste this wherever
        //H: thinks :3
        if(Deadlines.pastWithdrawal()) throw new IllegalArgumentException("Too late for withdrawal");
    }

    public static void Example_code_for_enrollment(){ //copy paste this whereverr
        if(Deadlines.pastEnrollment()) throw new IllegalArgumentException("Too late for enrollment");
    }

}