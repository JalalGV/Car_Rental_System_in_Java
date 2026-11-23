
public class Sedan extends Vehicle {

    // All the attributes that will be used : 
    private String transmission;
    private int seatCount;

    // Constructor
    public Sedan(int vehicleId, String brand, String model,
                 double dailyRate, boolean available,
                 String transmission, int seatCount) {
        super(vehicleId, brand, model, dailyRate, available);
    }

    // Getters
    public String getTransmission() {
        return transmission;
    }

    public int getSeatCount() {
        return seatCount;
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
