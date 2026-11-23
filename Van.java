
public class Van extends Vehicle {

    // All the attributes that will be used : 
    private int passengerCapacity;
    private double cargoCapacity;

    // Constructor
    public Van(int vehicleId, String brand, String model,
               double dailyRate, boolean available,
               int passengerCapacity, double cargoCapacity) {
        super(vehicleId, brand, model, dailyRate, available);
    }

    // Getters
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public double getCargoCapacity() {
        return cargoCapacity;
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
