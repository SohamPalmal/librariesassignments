package librariesassignments;

public class Bike {

    int cost;
    String brand;
    String colour;

    public Bike(int cost, String brand, String colour) {
        this.cost = cost;
        this.brand = brand;
        this.colour = colour;
    }

    public String toString() {
        return "Cost : " + cost +
               " Brand : " + brand +
               " Colour : " + colour;
    }

    public boolean equals(Object obj) {
        Bike b = (Bike) obj;
        return cost == b.cost &&
               brand.equals(b.brand) &&
               colour.equals(b.colour);
    }

    public int hashCode() {
        return cost + brand.hashCode() + colour.hashCode();
    }

    public static void main(String[] args) {

        Bike b1 = new Bike(150000, "Yamaha", "Blue");
        Bike b2 = new Bike(150000, "Yamaha", "Blue");

        System.out.println(b1);
        System.out.println(b2);

        System.out.println(b1.equals(b2));

        System.out.println(b1.hashCode());
        System.out.println(b2.hashCode());
    }
}
