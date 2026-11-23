
public class SUV extends Vehicle {

    // All the attributes that will be used : 
    private boolean fourWheelDrive;
    private int luggageCapacity;

    // Constructor
    public SUV(int vehicleId, String brand, String model,
               double dailyRate, boolean available,
               boolean fourWheelDrive, int luggageCapacity) {
        super(vehicleId, brand, model, dailyRate, available);
    }

    // Getters
    public boolean isFourWheelDrive() {
        return fourWheelDrive;
    }

    public int getLuggageCapacity() {
        return luggageCapacity;
    }

    // Overridden Methods
    @Override
    public double calculateRentalCost(int days) {
        return 0.0;
    }

    @Override
    public String getVehicleInfo() {
        return "";
    }
}
