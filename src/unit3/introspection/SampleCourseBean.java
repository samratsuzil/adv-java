package unit3.introspection;

public class SampleCourseBean {
    private String courseCode;
    private int credits;

    public SampleCourseBean() {}

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public void enrollStudent(String studentId) {
        System.out.println("Enrolled student: " + studentId);
    }
}
