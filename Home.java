package librariesassignments;

public class Home {

    String name;
    int cost;
    String colour;

    public Home(String name, int cost, String colour) {
        this.name = name;
        this.cost = cost;
        this.colour = colour;
    }

    public String toString() {
        return "Home Name : " + name +
               " Cost : " + cost +
               " Colour : " + colour;
    }

    public boolean equals(Object obj) {
        Home h = (Home) obj;
        return cost == h.cost &&
               name.equals(h.name) &&
               colour.equals(h.colour);
    }

    public int hashCode() {
        return cost + name.hashCode() + colour.hashCode();
    }

    public static void main(String[] args) {

        Home h1 = new Home("Dream Villa", 5000000, "White");
        Home h2 = new Home("Dream Villa", 5000000, "White");

        System.out.println(h1);
        System.out.println(h2);

        System.out.println(h1.equals(h2));

        System.out.println(h1.hashCode());
        System.out.println(h2.hashCode());
    }
}
