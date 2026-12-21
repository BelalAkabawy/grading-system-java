import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Tea {

    public static void main(String[] args) {
        GradingSystem system = new GradingSystem();
        Map<String, Course> courses = system.getCourses();
        Map<String, Instructor> instructors = system.getInstructors();
        Map<String, Student> students = new HashMap<>();
        Administrator systemAdmin = new Administrator("0", "Admin", "0000", "admin@system", Role.ADMINISTRATOR);

        seedData(system, courses, instructors, students, systemAdmin);

        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Welcome to the Grading System ===");
            System.out.println("1. Student");
            System.out.println("2. Instructor");
            System.out.println("3. Administrator");
            System.out.println("0. Exit");

            int choice = readInt(input, "Choose your role: ");

            switch (choice) {
                case 1:
                    studentMenu(input, system, courses, students, systemAdmin);
                    break;
                case 2:
                    instructorMenu(input, system, courses, instructors, students, systemAdmin);
                    break;
                case 3:
                    adminMenu(input, courses, instructors, systemAdmin);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        input.close();
    }

    private static void seedData(
            GradingSystem system,
            Map<String, Course> courses,
            Map<String, Instructor> instructors,
            Map<String, Student> students,
            Administrator systemAdmin) {

        Instructor[] initialInstructors = {
            new Instructor("111", "mister", "0190", "2@2", Role.INSTRUCTOR, "Biomed", AcademicTitle.LECTURER),
            new Instructor("112", "misteress", "0191", "3@3", Role.INSTRUCTOR, "Chem", AcademicTitle.PROFESSOR),
            new Instructor("113", "m", "0192", "4@4", Role.INSTRUCTOR, "Aero", AcademicTitle.TEACHING_ASSISTANT)
        };
        for (Instructor inst : initialInstructors) {
            instructors.put(inst.getId(), inst);
        }

        Student[] initialStudents = {
            new Student("01", "eren", "ereh@", "123"),
            new Student("02", "armin", "arm@", "124"),
            new Student("03", "x", "y@", "125"),
            new Student("04", "n", "n@", "126"),
            new Student("05", "m", "m@", "127"),
            new Student("06", "z", "z@", "128"),
            new Student("07", "w", "w@", "129"),
            new Student("08", "e", "e@", "130"),
            new Student("09", "r", "r@", "131"),
            new Student("10", "p", "p@", "132")
        };
        for (Student s : initialStudents) {
            students.put(s.getId(), s);
            system.addStudent(systemAdmin, s);
        }

        Course[] initialCourses = {
            new Course("21", "art", 4),
            new Course("22", "math", 2),
            new Course("23", "introduction", 1)
        };
        for (Course c : initialCourses) {
            c.addPlannedAssessment("Final Exam", 50, AssessmentType.EXAM);
            c.addPlannedAssessment("Assignment 1", 20, AssessmentType.ASSIGNMENT);
            c.addPlannedAssessment("Project", 30, AssessmentType.PROJECT);
            courses.put(c.getCode(), c);
        }
    }

    private static void studentMenu(
            Scanner input,
            GradingSystem system,
            Map<String, Course> courses,
            Map<String, Student> students,
            Administrator systemAdmin) {

        String id = readLine(input, "Enter your ID (" + formatStudentIds(students) + "): ");
        Student student = students.get(id);
        if (student == null) {
            String name = readLine(input, "Enter your name: ");
            String email = readLine(input, "Enter your email: ");
            String phone = readLine(input, "Enter your phone: ");
            student = new Student(id, name, email, phone);
            system.addStudent(systemAdmin, student);
            students.put(id, student);
            System.out.println("New student account created.");
        } else {
            System.out.println("Welcome back, " + student.getName() + "!");
        }

        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Student Menu (" + student.getName() + ") ---");
            System.out.println("1. Register for a course");
            System.out.println("2. View mark for a course");
            System.out.println("3. View marks for all registered courses");
            System.out.println("4. Calculate GPA");
            System.out.println("5. View registered courses");
            System.out.println("6. Withdraw from a course");
            System.out.println("0. Back to main menu");

            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1:
                    registerStudentForCourse(input, system, courses, student);
                    break;
                case 2:
                    viewSingleCourseMark(input, system, student);
                    break;
                case 3:
                    viewAllCourseMarks(student);
                    break;
                case 4:
                    double gpa = system.calculateGPA(student);
                    System.out.println("Your GPA: " + gpa);
                    break;
                case 5:
                    printRegisteredCourses(student);
                    break;
                case 6:
                    withdrawStudentFromCourse(input, system, student);
                    break;
                case 0:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerStudentForCourse(
            Scanner input, GradingSystem system, Map<String, Course> courses, Student student) {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("Available courses:");
        int index = 1;
        for (Course c : courses.values()) {
            System.out.println(index + ". Code: " + c.getCode() + " | Title: " + c.getTitle());
            index++;
        }
        String code = readLine(input, "Enter course code: ");
        Course course = system.getCourse(code);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (student.getRegisteredCourses().contains(course)) {
            System.out.println("You are already registered in this course.");
            return;
        }
        try {
            system.enrollStudent(student, course);
            System.out.println("Enrolled successfully!");
        } catch (StudentNotFoundException | CourseNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewSingleCourseMark(Scanner input, GradingSystem system, Student student) {
        if (student.getRegisteredCourses().isEmpty()) {
            System.out.println("You are not registered in any course.");
            return;
        }
        printRegisteredCourses(student);
        String code = readLine(input, "Enter course code: ");
        Course selected = system.getCourse(code);
        if (selected == null) {
            System.out.println("Course not found.");
            return;
        }
        Double grade = student.getCourseGrade(selected);
        if (grade == null) {
            System.out.println("No mark available for this course.");
        } else {
            System.out.println("Your mark: " + grade);
        }
    }

    private static void viewAllCourseMarks(Student student) {
        if (student.getCourseGrades().isEmpty()) {
            System.out.println("No marks available yet.");
            return;
        }
        for (Course c : student.getCourseGrades().keySet()) {
            System.out.println(c.getCode() + " | " + c.getTitle() + " : " + student.getCourseGrade(c));
        }
    }

    private static void printRegisteredCourses(Student student) {
        if (student.getRegisteredCourses().isEmpty()) {
            System.out.println("You are not registered in any course.");
            return;
        }
        System.out.println("Your registered courses:");
        for (Course c : student.getRegisteredCourses()) {
            System.out.println(c.getCode() + " | " + c.getTitle());
        }
    }

    private static void withdrawStudentFromCourse(Scanner input, GradingSystem system, Student student) {
        if (student.getRegisteredCourses().isEmpty()) {
            System.out.println("You are not registered in any course.");
            return;
        }
        printRegisteredCourses(student);
        String code = readLine(input, "Enter course code to withdraw from: ");
        Course course = system.getCourse(code);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (!student.getRegisteredCourses().contains(course)) {
            System.out.println("You are not registered in this course.");
            return;
        }
        try {
            system.withdrawStudent(student, course);
            System.out.println("Withdrawn successfully!");
        } catch (StudentNotFoundException | CourseNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void instructorMenu(
            Scanner input,
            GradingSystem system,
            Map<String, Course> courses,
            Map<String, Instructor> instructors,
            Map<String, Student> students,
            Administrator systemAdmin) {

        String id = readLine(input, "Enter your ID (" + formatInstructorIds(instructors) + "): ");
        Instructor instructor = instructors.get(id);
        if (instructor == null) {
            String name = readLine(input, "Enter your name: ");
            String email = readLine(input, "Enter your email: ");
            String phone = readLine(input, "Enter your phone: ");
            String department = readLine(input, "Enter your department: ");
            AcademicTitle title = readAcademicTitle(input);
            instructor = new Instructor(id, name, phone, email, Role.INSTRUCTOR, department, title);
            system.addInstructor(systemAdmin, instructor);
            System.out.println("New instructor account created.");
        } else {
            System.out.println("Welcome back, " + instructor.getName() + " (" + instructor.getAcademicTitle() + ")!");
        }

        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Instructor Menu (" + instructor.getName() + ") ---");
            System.out.println("1. View courses taught");
            System.out.println("2. View course grade statistics");
            System.out.println("3. View academic title");
            System.out.println("4. View department");
            System.out.println("5. View role");
            System.out.println("6. View top students in a course");
            System.out.println("7. View student transcript");
            System.out.println("8. Record student mark");
            System.out.println("0. Back to main menu");

            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1:
                    if (instructor.getCoursesTaught().isEmpty()) {
                        System.out.println("No courses assigned yet.");
                    } else {
                        for (Course c : instructor.getCoursesTaught()) {
                            System.out.println(c.getCode() + " | " + c.getTitle());
                        }
                    }
                    break;
                case 2:
                    String statsCode = readLine(input, "Enter course code (" + formatCourseCodes(courses) + "): ");
                    system.getCourseStatistics(statsCode);
                    break;
                case 3:
                    System.out.println(instructor.getAcademicTitle());
                    break;
                case 4:
                    System.out.println(instructor.getDepartment());
                    break;
                case 5:
                    System.out.println(instructor.getRole());
                    break;
                case 6:
                    viewTopStudents(input, system, courses, instructor);
                    break;
                case 7:
                    viewStudentTranscript(input, system, students, instructor);
                    break;
                case 8:
                    recordMarkFlow(input, system, courses, students, instructor);
                    break;
                case 0:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static AcademicTitle readAcademicTitle(Scanner input) {
        while (true) {
            System.out.println("Choose Academic Title:");
            System.out.println("1. LECTURER");
            System.out.println("2. TEACHING_ASSISTANT");
            System.out.println("3. PROFESSOR");
            int choice = readInt(input, "Choice: ");
            switch (choice) {
                case 1:
                    return AcademicTitle.LECTURER;
                case 2:
                    return AcademicTitle.TEACHING_ASSISTANT;
                case 3:
                    return AcademicTitle.PROFESSOR;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private static void viewTopStudents(
            Scanner input, GradingSystem system, Map<String, Course> courses, Instructor instructor) {
        String code = readLine(input, "Enter course code (" + formatCourseCodes(courses) + "): ");
        Course course = courses.get(code);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (!instructor.getCoursesTaught().contains(course)) {
            System.out.println("You can only view students in your own courses.");
            return;
        }
        int n = readInt(input, "How many top students? ");
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            return;
        }
        List<Student> top = system.getTopStudents(code, n);
        if (top.isEmpty()) {
            System.out.println("No marks recorded in this course yet.");
            return;
        }
        int rank = 1;
        for (Student st : top) {
            System.out.println(rank + ". " + st.getId() + " | " + st.getName() + " | " + st.getCourseGrade(course));
            rank++;
        }
    }

    private static void viewStudentTranscript(
            Scanner input, GradingSystem system, Map<String, Student> students, Instructor instructor) {
        String studentId = readLine(input, "Enter student ID (" + formatStudentIds(students) + "): ");
        Student student = students.get(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        boolean isMyStudent = false;
        for (Course c : instructor.getCoursesTaught()) {
            if (student.getRegisteredCourses().contains(c)) {
                isMyStudent = true;
                break;
            }
        }
        if (!isMyStudent) {
            System.out.println("This student is not registered in any of your courses.");
            return;
        }
        system.getStudentTranscript(studentId);
    }

    private static void recordMarkFlow(
            Scanner input,
            GradingSystem system,
            Map<String, Course> courses,
            Map<String, Student> students,
            Instructor instructor) {
        if (instructor.getAcademicTitle() != AcademicTitle.PROFESSOR) {
            System.out.println("Only a professor can set grades.");
            return;
        }
        Course course = courses.get(readLine(input, "Enter course code (" + formatCourseCodes(courses) + "): "));
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (!instructor.getCoursesTaught().contains(course)) {
            System.out.println("You can only set grades for your own courses.");
            return;
        }
        Student student = students.get(readLine(input, "Enter student ID (" + formatStudentIds(students) + "): "));
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        if (!student.getRegisteredCourses().contains(course)) {
            System.out.println("Student is not registered in this course.");
            return;
        }
        ArrayList<Assessment> plan = course.getAssessmentPlan();
        if (plan.isEmpty()) {
            System.out.println("This course has no assessment plan.");
            return;
        }
        System.out.println("Choose the assessment:");
        for (int i = 0; i < plan.size(); i++) {
            Assessment a = plan.get(i);
            System.out.println((i + 1) + ". " + a.getAssessmentName() + " (" + a.getAssessmentType() + ") out of " + a.getWeightage());
        }
        int planChoice = readInt(input, "Choice: ");
        if (planChoice < 1 || planChoice > plan.size()) {
            System.out.println("Invalid choice.");
            return;
        }
        Assessment selected = plan.get(planChoice - 1);
        double score = readDouble(input, "Student's mark (0 to " + selected.getWeightage() + "): ");
        if (score < 0 || score > selected.getWeightage()) {
            System.out.println("Invalid mark: it must be between 0 and " + selected.getWeightage());
            return;
        }
        try {
            system.recordMark(
                    instructor,
                    student,
                    course,
                    selected.getAssessmentName(),
                    selected.getWeightage(),
                    score,
                    selected.getAssessmentType());
            System.out.println("Mark recorded successfully.");
        } catch (InvalidMarkException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void adminMenu(
            Scanner input,
            Map<String, Course> courses,
            Map<String, Instructor> instructors,
            Administrator seededAdmin) {

        String id = readLine(input, "Enter your ID (" + seededAdmin.getId() + "=" + seededAdmin.getName() + "): ");
        Administrator admin;
        if (id.equals(seededAdmin.getId())) {
            admin = seededAdmin;
            System.out.println("Welcome back, " + admin.getName() + "!");
        } else {
            String name = readLine(input, "Enter your name: ");
            String phone = readLine(input, "Enter your phone: ");
            String email = readLine(input, "Enter your email: ");
            admin = new Administrator(id, name, phone, email, Role.ADMINISTRATOR);
            System.out.println("New administrator account created.");
        }

        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Administrator Menu ---");
            System.out.println("1. Assign instructor to a course");
            System.out.println("2. Show instructors in a course");
            System.out.println("3. Add course");
            System.out.println("4. Delete course");
            System.out.println("5. Display all courses info");
            System.out.println("0. Back to main menu");

            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1:
                    assignInstructorToCourse(input, admin, courses, instructors);
                    break;
                case 2:
                    showCourseInstructors(input, admin, courses);
                    break;
                case 3:
                    addCourseFlow(input, admin, courses);
                    break;
                case 4:
                    deleteCourseFlow(input, admin, courses);
                    break;
                case 5:
                    displayAllCourses(courses);
                    break;
                case 0:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void assignInstructorToCourse(
            Scanner input,
            Administrator admin,
            Map<String, Course> courses,
            Map<String, Instructor> instructors) {
        Course course = courses.get(readLine(input, "Course code (" + formatCourseCodes(courses) + "): "));
        Instructor instructor = instructors.get(readLine(input, "Instructor ID (" + formatInstructorIds(instructors) + "): "));
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (instructor == null) {
            System.out.println("Instructor not found.");
            return;
        }
        if (course.getInstructors().contains(instructor)) {
            System.out.println("This instructor is already assigned to the course.");
            return;
        }
        admin.setInstructor(course, instructor);
        instructor.getCoursesTaught().add(course);
        System.out.println("Instructor assigned.");
    }

    private static void showCourseInstructors(
            Scanner input, Administrator admin, Map<String, Course> courses) {
        Course course = courses.get(readLine(input, "Enter course code (" + formatCourseCodes(courses) + "): "));
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        ArrayList<Instructor> list = admin.courseInstructors(course);
        if (list.isEmpty()) {
            System.out.println("No instructors assigned to this course.");
            return;
        }
        for (Instructor inst : list) {
            System.out.println(inst.getId() + " | " + inst.getName());
        }
    }

    private static void addCourseFlow(Scanner input, Administrator admin, Map<String, Course> courses) {
        String code = readLine(input, "Course code: ");
        if (courses.containsKey(code)) {
            System.out.println("A course with this code already exists.");
            return;
        }
        String title = readLine(input, "Course title: ");
        int hours = readInt(input, "Course credit hours: ");
        Course newCourse = new Course(code, title, hours);

        while (!newCourse.hasRequiredAssessments()) {
            System.out.println("Add an assessment (needs EXAM, ASSIGNMENT, PROJECT, total weightage = 100). Planned so far: "
                    + newCourse.getPlannedWeightage());
            String planName = readLine(input, "Assessment name: ");
            int typeChoice = readInt(input, "Assessment type (1: EXAM, 2: ASSIGNMENT, 3: PROJECT): ");
            AssessmentType type;
            switch (typeChoice) {
                case 1:
                    type = AssessmentType.EXAM;
                    break;
                case 2:
                    type = AssessmentType.ASSIGNMENT;
                    break;
                case 3:
                    type = AssessmentType.PROJECT;
                    break;
                default:
                    System.out.println("Invalid assessment type.");
                    continue;
            }
            double weight = readDouble(input, "Weightage: ");
            if (weight <= 0 || newCourse.getPlannedWeightage() + weight > 100) {
                System.out.println("Invalid weightage: must be positive and total cannot exceed 100.");
                continue;
            }
            newCourse.addPlannedAssessment(planName, weight, type);
            if (newCourse.getPlannedWeightage() == 100 && !newCourse.hasRequiredAssessments()) {
                System.out.println("Total is 100 but a required type is missing. Starting the plan again.");
                newCourse.getAssessmentPlan().clear();
            }
        }

        admin.addCourse(courses, newCourse);
        System.out.println("Course added.");
    }

    private static void deleteCourseFlow(Scanner input, Administrator admin, Map<String, Course> courses) {
        Course course = courses.get(readLine(input, "Course code (" + formatCourseCodes(courses) + "): "));
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        admin.deleteCourse(courses, course);
        System.out.println("Course deleted.");
    }

    private static void displayAllCourses(Map<String, Course> courses) {
        if (courses.isEmpty()) {
            System.out.println("There are no courses in the system.");
            return;
        }
        for (Course c : courses.values()) {
            System.out.println("Course Code: " + c.getCode());
            System.out.println("Title: " + c.getTitle());
            System.out.println("Credit Hours: " + c.getCourseCreditHours());
            System.out.println("Enrolled Students: " + c.getEnrolledStudents().size());
            System.out.print("Instructors: ");
            if (c.getInstructors().isEmpty()) {
                System.out.println("None");
            } else {
                System.out.println();
                for (Instructor inst : c.getInstructors()) {
                    System.out.println("  - " + inst.getName());
                }
            }
            System.out.println();
        }
    }

    private static String formatStudentIds(Map<String, Student> students) {
        if (students.isEmpty()) return "none";
        StringBuilder sb = new StringBuilder();
        for (Student s : students.values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(s.getId()).append("=").append(s.getName());
        }
        return sb.toString();
    }

    private static String formatInstructorIds(Map<String, Instructor> instructors) {
        if (instructors.isEmpty()) return "none";
        StringBuilder sb = new StringBuilder();
        for (Instructor inst : instructors.values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(inst.getId()).append("=").append(inst.getName())
              .append("/").append(inst.getAcademicTitle());
        }
        return sb.toString();
    }

    private static String formatCourseCodes(Map<String, Course> courses) {
        if (courses.isEmpty()) return "none";
        StringBuilder sb = new StringBuilder();
        for (Course c : courses.values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(c.getCode()).append("=").append(c.getTitle());
        }
        return sb.toString();
    }

    private static String readLine(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static double readDouble(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}
