package librariesassignments;

public class Car {

    int cost;
    String modelName;
    String type;

    public Car(int cost, String modelName, String type) {
        this.cost = cost;
        this.modelName = modelName;
        this.type = type;
    }

    public String toString() {
        return "Cost : " + cost +
               " Model : " + modelName +
               " Type : " + type;
    }

    public boolean equals(Object obj) {
        Car c = (Car) obj;
        return cost == c.cost &&
               modelName.equals(c.modelName) &&
               type.equals(c.type);
    }

    public int hashCode() {
        return cost + modelName.hashCode() + type.hashCode();
    }

    public static void main(String[] args) {

        Car c1 = new Car(800000, "Hyundai Creta", "Petrol");
        Car c2 = new Car(800000, "Hyundai Creta", "Petrol");

        System.out.println(c1);
        System.out.println(c2);

        System.out.println(c1.equals(c2));

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
    }
}
