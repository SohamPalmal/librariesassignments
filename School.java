package librariesassignments;

public class School {

    String name;
    String grade;
    int strength;

    public School(String name, String grade, int strength) {
        this.name = name;
        this.grade = grade;
        this.strength = strength;
    }

    public String toString() {
        return "School : " + name +
               " Grade : " + grade +
               " Strength : " + strength;
    }

    public boolean equals(Object obj) {
        School s = (School) obj;
        return strength == s.strength &&
               name.equals(s.name) &&
               grade.equals(s.grade);
    }

    public int hashCode() {
        return strength + name.hashCode() + grade.hashCode();
    }

    public static void main(String[] args) {

        School s1 = new School("ABC School", "A", 1200);
        School s2 = new School("ABC School", "A", 1200);

        System.out.println(s1);
        System.out.println(s2);

        System.out.println(s1.equals(s2));

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
    }
}