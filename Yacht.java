
public class Yacht extends Vehicle {

    // All the attributes that will be used : 
    private int cabinCount;
    private boolean crewIncluded;
    private int passengerCapacity;

    // Constructor
    public Yacht(int vehicleId, String brand, String model,
                 double dailyRate, boolean available,
                 int cabinCount, boolean crewIncluded,
                 int passengerCapacity) {
        super(vehicleId, brand, model, dailyRate, available);
    }

    // Getters
    public int getCabinCount() {
        return cabinCount;
    }

    public boolean isCrewIncluded() {
        return crewIncluded;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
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
