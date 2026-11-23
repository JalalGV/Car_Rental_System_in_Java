
public abstract class Vehicle {

    // All the attributes that will be used : 
    protected int vehicleId;
    protected String brand;
    protected String model;
    protected double dailyRate;
    protected boolean available;

    // Constructor
    public Vehicle(int vehicleId, String brand, String model,
                   double dailyRate, boolean available) {
    }

    // Getters and Setters
    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
    }

    // Abstract Method
    public abstract double calculateRentalCost(int days);

    // Other Methods
    public String getVehicleInfo() {
        return "";
    }

    @Override
    public String toString() {
        return "";
    }
}
