
public class Helicopter extends Vehicle {

    // All the attributes that will be used : 
    private double flightRange;
    private boolean pilotIncluded;
    private int passengerCapacity;

    
    public Helicopter(int vehicleId, String brand, String model,
                      double dailyRate, boolean available,
                      double flightRange, boolean pilotIncluded,
                      int passengerCapacity) {
        super(vehicleId, brand, model, dailyRate, available);
    }

    
    public double getFlightRange() {
        return flightRange;
    }

    public boolean isPilotIncluded() {
        return pilotIncluded;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    
    @Override
    public double calculateRentalCost(int days) {
        return 0.0;
    }

    @Override
    public String getVehicleInfo() {
        return "";
    }
}
