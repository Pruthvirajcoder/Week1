import java.util.*;

// Student class
class Student {

    //Encasulation
    private int id;
    private String name;


    //Constroctor
    public Student(int id, String name) {
        this.id = id; //this keyword
        this.name = name;
    }

    //Get method

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    //ToString method
    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}

// Course class
class Course {

    //Access modifier
    private int id;
    private String name;

    public Course(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Course{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}

// Main class
public class Main {
    // Scanner class
    private static Scanner scanner = new Scanner(System.in);
    //Collection Framework
    private static List<Student> students = new ArrayList<>();
    private static List<Course> courses = new ArrayList<>();
    private static Map<Integer, Set<Integer>> enrollments = new HashMap<>();


    //method
    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();//Input from user
        scanner.nextLine(); // consume newline
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }

    private static void addCourse() {
        System.out.print("Enter course ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // consume newline
        System.out.print("Enter course name: ");
        String name = scanner.nextLine();

        courses.add(new Course(id, name));
        System.out.println("Course added successfully!");
    }

    private static void enrollStudent() {
        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Enter course ID: ");
        int courseId = scanner.nextInt();

        enrollments.putIfAbsent(studentId, new HashSet<>());
        enrollments.get(studentId).add(courseId);

        System.out.println("Student enrolled successfully!");
    }

    private static void displayStudents() {
        System.out.println("\n--- Students ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void displayCourses() {
        System.out.println("\n--- Courses ---");
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private static void displayStudentCourses() {
        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();

        Set<Integer> courseIds = enrollments.get(studentId);
        if (courseIds == null || courseIds.isEmpty()) {
            System.out.println("No courses enrolled for this student.");
            return;
        }

        System.out.println("Courses for student ID " + studentId + ":");
        for (int courseId : courseIds) {
            for (Course course : courses) {
                if (course.getId() == courseId) {
                    System.out.println(course);
                }
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Display Courses for a Student");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            Map<Integer,String> stu=new HashMap<>();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    Main.addStudent();
                    break;
                case 2:
                    addCourse();
                    break;
                case 3:
                    enrollStudent();
                    break;
                case 4:
                    displayStudents();
                    break;
                case 5:
                    displayCourses();
                    break;
                case 6:
                    displayStudentCourses();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


}
