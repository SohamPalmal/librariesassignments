package librariesassignments;

public class Mobile {

    int cost;
    String modelName;
    String colour;

    public Mobile(int cost, String modelName, String colour) {
        this.cost = cost;
        this.modelName = modelName;
        this.colour = colour;
    }

    public String toString() {
        return "Cost : " + cost +
               " Model : " + modelName +
               " Colour : " + colour;
    }

    public boolean equals(Object obj) {
        Mobile m = (Mobile) obj;
        return cost == m.cost &&
               modelName.equals(m.modelName) &&
               colour.equals(m.colour);
    }

    public int hashCode() {
        return cost + modelName.hashCode() + colour.hashCode();
    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile(25000, "Samsung S25", "Black");
        Mobile m2 = new Mobile(25000, "Samsung S25", "Black");

        System.out.println(m1);
        System.out.println(m2);

        System.out.println(m1.equals(m2));

        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());
    }
}