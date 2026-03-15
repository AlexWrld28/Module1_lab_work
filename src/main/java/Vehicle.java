public class Vehicle {
    // Number of wheels the vehicle has.
    private int numberOfWheels;
    // Exterior color of the vehicle.
    private String color;
    // Engine displacement in liters.
    private float engineSize;
    // Fuel type used by the vehicle (e.g., Gasoline, Diesel, Electric).
    private String fuelType;

    // Constructor to initialize all vehicle attributes.
    public Vehicle(int numberOfWheels, String color, float engineSize, String fuelType) {
        this.numberOfWheels = numberOfWheels;
        this.color = color;
        this.engineSize = engineSize;
        this.fuelType = fuelType;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public float getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(float engineSize) {
        this.engineSize = engineSize;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }
}
