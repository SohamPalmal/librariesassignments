package librariesassignments;

public class Cloth {

    String colour;
    int cost;
    String size;

    public Cloth(String colour, int cost, String size) {
        this.colour = colour;
        this.cost = cost;
        this.size = size;
    }

    public String toString() {
        return "Colour : " + colour +
               " Cost : " + cost +
               " Size : " + size;
    }

    public boolean equals(Object obj) {
        Cloth c = (Cloth) obj;
        return cost == c.cost &&
               colour.equals(c.colour) &&
               size.equals(c.size);
    }

    public int hashCode() {
        return cost + colour.hashCode() + size.hashCode();
    }

    public static void main(String[] args) {

        Cloth c1 = new Cloth("Black", 1200, "XL");
        Cloth c2 = new Cloth("Black", 1200, "XL");

        System.out.println(c1);
        System.out.println(c2);

        System.out.println(c1.equals(c2));

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
    }
}