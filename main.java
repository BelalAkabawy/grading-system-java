import java.util.*;

public class main {

    public static void main(String[] args){
        
        GradingSystem system = new GradingSystem();

        Map<String, Course> courses = system.getCourses();
        Map<String, Instructor> instructors = system.getInstructors();

         boolean continues=true;
         boolean continues2=true;
        Scanner input = new Scanner(System.in);

        do {
        System.out.println("Welcome to our system");
        System.out.println("Please choose your role:");
        System.out.println("1. Student");
        System.out.println("2. Instructor");
        System.out.println("3. Administrator");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            System.out.println("Please enter your ID:");
            String id = input.nextLine();

            System.out.println("Please enter your name:");
            String name = input.nextLine();

            System.out.println("Please enter your email:");
            String email = input.nextLine();

            System.out.println("Please enter your phone:");
            String phone = input.nextLine();

            Student student1 =
                new Student(id, name, email, phone);

            do{System.out.println("What would you like to do?");
            System.out.println("1. Register to a course");
            System.out.println("2. Get course mark");
            System.out.println("3. Get total mark for each registed cources");
            System.out.println("4. Get GPA");
            System.out.println("5. Get all registered courses");
            System.out.println("6. Withdraw a course");

            int stu = input.nextInt();

            switch (stu) {

                case 1://Register to a course
                    System.out.println("please choice which course you want to attend and enter it code");
                    system.printCourses();
                    String code = input.next();
                   Course course = system.getCourse(code);
                   system.enrollStudent(student1, course); 
                   System.out.println("Enrolled successfully!");
                   break;

                case 2:// Get course mark
                    System.out.println("choose which cource mark you what to see");
                    for (Course c : student1.getRegisteredCourses()) {System.out.println(c.getCode() + " | " + c.getTitle());}
                    String code1= input.next();
                    Course selected = system.getCourse(code1);
                    Double grade = student1.getCourseGrade(selected);
                    if (grade == null) {System.out.println("No mark available for this course.");} 
                    else {System.out.println("Your mark: " + grade);}
                    
                    break;
                
                case 3:// Get total marks of the registed cources
                    if (student1.getCourseGrades().isEmpty()) {System.out.println("No marks available yet.");break;}
                    for (Course c : student1.getCourseGrades().keySet()) {
                    System.out.println(c.getCode() + " | " + c.getTitle() + " : " + student1.getCourseGrade(c));}
                    break;    

                case 4:// Get total mark
                double total = system.calculateGPA(student1);
                System.out.println("Your total mark: " + total);
                    break;

                case 5:
                    // Get registered courses
                    System.out.println("Your registered courses:");
                    for (Course c : student1.getRegisteredCourses()) { System.out.println(c.getCode() + " | " + c.getTitle());}
                    break;

                case 6:// 6. Withdraw a course
                System.out.println("Choose the course you want to withdraw from (enter course code):");
                for (Course c : student1.getRegisteredCourses()) { System.out.println(c.getCode() + " | " + c.getTitle());}
                String withdrawCode = input.next();
                Course toWithdraw = system.getCourse(withdrawCode);
                system.withdrawStudent(student1, toWithdraw);
                System.out.println("Withdrawn successfully!");
                break;
       
            
                default:
                   System.out.println("Would you like to continue as student? true/false");
                 continues= input.nextBoolean();
                  System.out.println("Invalid choice");}} while (continues);
                    
     


            }

        

      else if (choice == 2) {
            // Instructor menu
            System.out.println("Please enter your ID:");
            String id = input.nextLine();

            System.out.println("Please enter your name:");
            String name = input.nextLine();

            System.out.println("Please enter your email:");
            String email = input.nextLine();

            System.out.println("Please enter your phone:");
            String phone = input.nextLine();

                System.out.println("Please enter your department:");
            String department = input.nextLine();

            System.out.println("Choose Academic Title:\n 1: LECTURER\n2: TEACHING_ASSISTANT\n 3: PROFESSOR ");
            int titleChoice = input.nextInt();

       AcademicTitle academicTitle= AcademicTitle.LECTURER;
            switch (titleChoice) {
          case 1:
                academicTitle = AcademicTitle.LECTURER;

                break;
          case 2:
                 academicTitle = AcademicTitle.TEACHING_ASSISTANT;
                break;
          case 3:
                academicTitle = AcademicTitle.PROFESSOR;
                break;
          default:
             System.out.println(" Invalid Choice");
                }

            

            Instructor instructor1 = new Instructor(id, name, phone, email, Role.INSTRUCTOR, department, academicTitle);
             boolean continutes=true;
       do {
            System.out.println("What would you like to do?");
            System.out.println("1. Get Courses Taught");
            System.out.println("2. Get Grade Statistics");
            System.out.println("3. Get Academic Title");
            System.out.println("4. Get Department");
            //System.out.println("5. Get Role");

           int choice1= input.nextInt();

            switch (choice1) {
    case 1:
        // Get Courses Taught
        System.out.println(instructor1.getCoursesTaught());
        break;

    case 2:
        // Get Grade Statistics
        System.out.println("Please type in the desired course's code");
            String cc= input.nextLine();

         instructor1.getGradeStats(system, cc);
        break;

    case 3:
         // Get Department
        System.out.println(instructor1.getDepartment());
        break;

    case 4:
            // Get Academic Title
        System.out.println(instructor1.getAcademicTitle());
        break;
     

     case 5:
        // Get Role
        System.out.println(instructor1.getRole());
         break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Would you like to continue? true/false");
    
         System.out.println("Would you like to continue as instructor? true/false");
        continues= input.nextBoolean();
        System.out.println("Invalid choice"); } while (continues);
      }

  
    


      else if (choice == 3) {
          // Administrator menu
       System.out.println("Please enter your ID:");
       String id = input.nextLine();

       System.out.println("Please enter your name:");
       String name = input.nextLine();
       System.out.println("Please enter your phone:");
       String phone = input.nextLine();
       System.out.println("Please enter your email:");
       String email = input.nextLine();
       Administrator administrator1 = new Administrator(id, name, phone, email, Role.ADMINISTRATOR);

        
       do { System.out.println("What would you like to do?");
        System.out.println("1. add instructor to a course ");
        System.out.println("2. show instructors in the course");
        System.out.println("3. add course ");
        System.out.println("4. delete course");
        System.out.println("5. display course info");
        int admin = input.nextInt();
       

    switch (admin) {
    case 1: {

        System.out.print("Course code: ");
        Course course = courses.get(input.nextLine());
        System.out.print("Instructor ID: ");
        Instructor instructor= instructors.get(input.nextLine());
        administrator1.setInstructor(course, instructor );
        System.out.println("Instructor added.");

        break;
    }
    case 2: {
           System.out.print("Enter Course code: ");
         Course course = courses.get(input.nextLine());
         ArrayList insts = course.getInstructors();
         
         for (int i = 0; i < insts.size(); i++) {
          System.out.println(insts.get(i));
            }

        break;
    }
    case 3: {
        System.out.println("Course code: ");
        String code = input.nextLine();
        
        System.out.println("Course name: ");
        String title = input.nextLine();
        System.out.println("enter course Credit Hours");
        int hour = input.nextInt();

        Course newCourse = new Course(code, title, hour); 
        administrator1.addCourse(courses, newCourse);
        System.out.println("Course added.");
        break;
        }
    case 4: 
        System.out.print("Course code: ");
        Course course = courses.get(input.nextLine());

        if (course != null) {
            administrator1.deleteCourse(courses, course);
            System.out.println("Course deleted.");
        } else {
            System.out.println("Course not found.");
        }
        break;

    case 5:

        system.getCoursesInfo(administrator1);
        


        break;
        default:System.out.println("Invalid choice");
        }
        System.out.println("Would you like to continue as admin? true/false");
        continues= input.nextBoolean();
        } while (continues);
    
            System.out.println("Would you like to continue in the system (switch roles)? true/false");
            continues2= input.nextBoolean();
    
          }  } while (continues2);


        
    
    }}
    
    












