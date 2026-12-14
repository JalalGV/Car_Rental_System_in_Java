import java.util.ArrayList;

public class RentalSystem {

    private ArrayList<Vehicle> vehicles;
    private ArrayList<Customer> customers;
    private ArrayList<Reservation> reservations;

    public RentalSystem() {
        vehicles = new ArrayList<>();
        customers = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null &&
                findVehicle(vehicle.getVehicleId()) == null) {

            vehicles.add(vehicle);
        }
    }

    public void addCustomer(Customer customer) {
        if (customer != null &&
                findCustomer(customer.getPersonId()) == null) {

            customers.add(customer);
        }
    }

    public boolean addReservation(Reservation reservation) {

        if (reservation == null)
            return false;

        Vehicle vehicle = reservation.getVehicle();
        Customer customer = reservation.getCustomer();

        if (vehicle == null || customer == null)
            return false;

        if (!vehicles.contains(vehicle))
            return false;

        if (!customers.contains(customer))
            return false;

        if (!vehicle.isAvailable())
            return false;

        if (findReservation(reservation.getReservationId()) != null)
            return false;

        if (reservation.getStartDate() == null ||
                reservation.getEndDate() == null)
            return false;

        if (!reservation.getEndDate().isAfter(
                reservation.getStartDate()))
            return false;

        reservation.confirmReservation();
        vehicle.setAvailable(false);
        reservations.add(reservation);

        return true;
    }

    public Vehicle findVehicle(int id) {

        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleId() == id)
                return vehicle;
        }

        return null;
    }

    public Customer findCustomer(int id) {

        for (Customer customer : customers) {
            if (customer.getPersonId() == id)
                return customer;
        }

        return null;
    }

    public Reservation findReservation(int id) {

        for (Reservation reservation : reservations) {
            if (reservation.getReservationId() == id)
                return reservation;
        }

        return null;
    }

    public void cancelReservation(int id) {

        Reservation reservation = findReservation(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if ("cancelled".equalsIgnoreCase(reservation.getStatus()) ||
                "canceled".equalsIgnoreCase(reservation.getStatus())) {
            System.out.println("Reservation is already cancelled.");
            return;
        }

        reservation.cancelReservation();
        reservation.getVehicle().setAvailable(true);

        System.out.println("Reservation cancelled successfully.");
    }

    public void displayAvailableVehicles() {

        boolean found = false;

        System.out.println("\n--- Available Vehicles ---");

        for (Vehicle vehicle : vehicles) {

            if (vehicle.isAvailable()) {
                System.out.println(vehicle.getVehicleInfo());
                found = true;
            }
        }

        if (!found)
            System.out.println("No available vehicles.");
    }

    public void displayCustomers() {

        System.out.println("\n--- Customers ---");

        if (customers.isEmpty()) {
            System.out.println("No registered customers.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    public void displayReservations() {

        System.out.println("\n--- Reservations ---");

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation reservation : reservations) {
            System.out.println(reservation.getReservationDetails());
        }
    }
}