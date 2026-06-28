package librariesassignments;

public class Employee {

    int empId;
    double empSal;
    String empGrade;

    public Employee(int empId, double empSal, String empGrade) {
        this.empId = empId;
        this.empSal = empSal;
        this.empGrade = empGrade;
    }

    public String toString() {
        return "Employee ID : " + empId +
               " Salary : " + empSal +
               " Grade : " + empGrade;
    }

    public boolean equals(Object obj) {
        Employee e = (Employee) obj;
        return empId == e.empId &&
               empSal == e.empSal &&
               empGrade.equals(e.empGrade);
    }

    public int hashCode() {
        return empId + (int) empSal + empGrade.hashCode();
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(101, 45000, "A");
        Employee e2 = new Employee(101, 45000, "A");

        System.out.println(e1);
        System.out.println(e2);

        System.out.println(e1.equals(e2));

        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
    }
}