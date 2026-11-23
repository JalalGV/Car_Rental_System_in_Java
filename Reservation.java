import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;


public class Reservation {

    private int reservationId;
    private Customer customer;
    private Vehicle vehicle;
    private RentalService rentalService;
    private ArrayList<AdditionalService> additionalServices;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private static int nextReservationId = 1;

    public Reservation(int reservationId, Customer customer, Vehicle vehicle,
                       RentalService rentalService, LocalDate startDate, LocalDate endDate) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.rentalService = rentalService;
        this.startDate = startDate;
        this.endDate = endDate;
        this.additionalServices = new ArrayList<>();
        this.status = "PENDING";
        nextReservationId++;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public RentalService getRentalService() {
        return rentalService;
    }

    public ArrayList<AdditionalService> getAdditionalServices() {
        return additionalServices;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getStatus() {
        return status;
    }

   
    public int calculateDays() {
        return (int) ChronoUnit.DAYS.between(startDate, endDate);
    }

 
    public double calculateTotal() {
        int days = calculateDays();

        
        double total = vehicle.calculateRentalCost(days);

        for (AdditionalService service : additionalServices) {
            total += service.calculateServiceCost(days);
        }

        if (rentalService != null && rentalService.isEligible(days)) {
            total -= rentalService.calculateDiscount(total);
        }
        return total;
    }

    public void addAdditionalService(AdditionalService service) {
        additionalServices.add(service);
    }

    public void removeAdditionalService(AdditionalService service) {
        additionalServices.remove(service);
    }

    public void confirmReservation() {
        status = "CONFIRMED";
    }

    public void cancelReservation() {
        status = "CANCELLED";
    }

    public String getReservationDetails() {
        return "Reservation #" + reservationId
                + " | " + startDate + " to " + endDate
                + " | " + calculateDays() + " days"
                + " | Status: " + status
                + " | Extras: " + additionalServices.size();
    }
}