//Main Class (Using Object & Scanner)
import java.util.Scanner;

public class CourseManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of courses: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Course[] courses = new Course[n];

        // Input
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Course " + (i + 1));

            System.out.print("Course ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Course Name: ");
            String name = sc.nextLine();

            System.out.print("Instructor Name: ");
            String instructor = sc.nextLine();

            System.out.print("Duration (days): ");
            int duration = sc.nextInt();

            courses[i] = new Course(id, name, instructor, duration);
        }

        // Display
        System.out.println("\n--- Course Details ---");
        for (Course c : courses) {
            c.displayCourse();
        }

        sc.close();
    }
}