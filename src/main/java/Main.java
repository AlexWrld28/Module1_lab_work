public class Main {
    public static void main(String[] args) {
        // Create and test a Vehicle object.
        Vehicle vehicle = new Vehicle(2, "Blue", 1.2f, "Gasoline");
        System.out.println("Vehicle Information:");
        System.out.println("Number of Wheels: " + vehicle.getNumberOfWheels());
        System.out.println("Color: " + vehicle.getColor());
        System.out.println("Engine Size: " + vehicle.getEngineSize());
        System.out.println("Fuel Type: " + vehicle.getFuelType());
        System.out.println();

        // Update some Vehicle values with setters.
        vehicle.setColor("Black");
        vehicle.setEngineSize(1.6f);
        System.out.println("Updated Vehicle Color: " + vehicle.getColor());
        System.out.println("Updated Vehicle Engine Size: " + vehicle.getEngineSize());
        System.out.println();

        // Create and test a Car object.
        Car car = new Car(4, "Red", 2.0f, "Gasoline", "Toyota");
        car.honk();
        car.displayInfo();
    }
}
