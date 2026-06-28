package librariesassignments;

public class Laptop {

    String name;
    int cost;
    String brand;

    public Laptop(String name, int cost, String brand) {
        this.name = name;
        this.cost = cost;
        this.brand = brand;
    }

    public String toString() {
        return "Laptop Name : " + name +
               " Cost : " + cost +
               " Brand : " + brand;
    }

    public boolean equals(Object obj) {
        Laptop l = (Laptop) obj;
        return cost == l.cost &&
               name.equals(l.name) &&
               brand.equals(l.brand);
    }

    public int hashCode() {
        return cost + name.hashCode() + brand.hashCode();
    }

    public static void main(String[] args) {

        Laptop l1 = new Laptop("Inspiron", 65000, "Dell");
        Laptop l2 = new Laptop("Inspiron", 65000, "Dell");

        System.out.println(l1);
        System.out.println(l2);

        System.out.println(l1.equals(l2));

        System.out.println(l1.hashCode());
        System.out.println(l2.hashCode());
    }
}
