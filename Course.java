package librariesassignments;

public class Course {

    String courseName;
    String universityName;
    int examCost;

    public Course(String courseName, String universityName, int examCost) {
        this.courseName = courseName;
        this.universityName = universityName;
        this.examCost = examCost;
    }

    public String toString() {
        return "Course Name : " + courseName +
               " University : " + universityName +
               " Exam Cost : " + examCost;
    }

    public boolean equals(Object obj) {
        Course c = (Course) obj;
        return examCost == c.examCost &&
               courseName.equals(c.courseName) &&
               universityName.equals(c.universityName);
    }

    public int hashCode() {
        return examCost +
               courseName.hashCode() +
               universityName.hashCode();
    }

    public static void main(String[] args) {

        Course c1 = new Course("B.Tech", "MAKAUT", 1200);
        Course c2 = new Course("B.Tech", "MAKAUT", 1200);

        System.out.println(c1);
        System.out.println(c2);

        System.out.println(c1.equals(c2));

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
    }
}