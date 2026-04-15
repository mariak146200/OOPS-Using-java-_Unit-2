//Course Class (Encapsulation)
class Course {
    private int courseId;
    private String courseName;
    private String instructor;
    private int duration;

    // Constructor
    public Course(int courseId, String courseName, String instructor, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getDuration() {
        return duration;
    }

    // Display method
    public void displayCourse() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Duration: " + duration + " days");
        System.out.println("---------------------------");
    }
}
