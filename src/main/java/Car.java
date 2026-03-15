public class Car extends Vehicle {
    // Brand name of the car.
    private String brand;

    // Constructor initializes inherited attributes and brand.
    public Car(int numberOfWheels, String color, float engineSize, String fuelType, String brand) {
        super(numberOfWheels, color, engineSize, fuelType);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Prints a simple horn sound message.
    public void honk() {
        System.out.println("Honk, honk!");
    }

    // Displays all car details, including inherited vehicle attributes.
    public void displayInfo() {
        System.out.println("Car Information:");
        System.out.println("Brand: " + brand);
        System.out.println("Number of Wheels: " + getNumberOfWheels());
        System.out.println("Color: " + getColor());
        System.out.println("Engine Size: " + getEngineSize());
        System.out.println("Fuel Type: " + getFuelType());
    }
}
