package librariesassignments;

public class TV {

    int cost;
    String brand;
    String type;

    public TV(int cost, String brand, String type) {
        this.cost = cost;
        this.brand = brand;
        this.type = type;
    }

    public String toString() {
        return "Cost : " + cost +
               " Brand : " + brand +
               " Type : " + type;
    }

    public boolean equals(Object obj) {
        TV t = (TV) obj;
        return cost == t.cost &&
               brand.equals(t.brand) &&
               type.equals(t.type);
    }

    public int hashCode() {
        return cost + brand.hashCode() + type.hashCode();
    }

    public static void main(String[] args) {

        TV t1 = new TV(50000, "Sony", "LED");
        TV t2 = new TV(50000, "Sony", "LED");

        System.out.println(t1);
        System.out.println(t2);

        System.out.println(t1.equals(t2));

        System.out.println(t1.hashCode());
        System.out.println(t2.hashCode());
    }
}