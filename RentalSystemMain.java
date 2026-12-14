import java.util.Scanner;
import java.time.LocalDate;

public class RentalSystemMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		RentalSystem system = new RentalSystem();

		int choice;

		do {

			System.out.println("\n--- Car Rental System ---");
			System.out.println("1. Add Vehicle");
			System.out.println("2. Add Customer");
			System.out.println("3. Display Available Vehicles");
			System.out.println("4. Display Customers");
			System.out.println("5. Create Reservation");
			System.out.println("6. Display Reservations");
			System.out.println("7. Cancel Reservation");
			System.out.println("8. Exit");
			System.out.print("Enter your choice: ");

			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

				case 1: {

					System.out.print("Enter vehicle ID: ");
					int id = sc.nextInt();
					sc.nextLine();

					if (system.findVehicle(id) != null) {
						System.out.println("Vehicle already exists.");
						break;
					}

					System.out.print("Enter brand: ");
					String brand = sc.nextLine();

					System.out.print("Enter model: ");
					String model = sc.nextLine();

					System.out.print("Enter daily rate: ");
					double rate = sc.nextDouble();
					sc.nextLine();

					System.out.print("Enter vehicle type (Sedan/SUV/Van/Yacht/Helicopter): ");
					String type = sc.nextLine();

					Vehicle vehicle;

					switch (type.toLowerCase()) {

						case "sedan":

							System.out.print("Enter transmission: ");
							String transmission = sc.nextLine();

							System.out.print("Enter seat count: ");
							int seats = sc.nextInt();

							vehicle = new Sedan(
									id, brand, model, rate, true,
									transmission, seats);

							break;

						case "suv":

							System.out.print("Four wheel drive (true/false): ");
							boolean fourWheelDrive = sc.nextBoolean();

							System.out.print("Enter luggage capacity: ");
							int luggage = sc.nextInt();

							vehicle = new SUV(
									id, brand, model, rate, true,
									fourWheelDrive, luggage);

							break;

						case "van":

							System.out.print("Enter passenger capacity: ");
							int passengers = sc.nextInt();

							System.out.print("Enter cargo capacity: ");
							double cargo = sc.nextDouble();

							vehicle = new Van(
									id, brand, model, rate, true,
									passengers, cargo);

							break;

						case "yacht":

							System.out.print("Enter cabin count: ");
							int cabins = sc.nextInt();

							System.out.print("Crew included (true/false): ");
							boolean crew = sc.nextBoolean();

							System.out.print("Enter passenger capacity: ");
							int yachtPassengers = sc.nextInt();

							vehicle = new Yacht(
									id, brand, model, rate, true,
									cabins, crew, yachtPassengers);

							break;

						case "helicopter":

							System.out.print("Enter flight range: ");
							double range = sc.nextDouble();

							System.out.print("Pilot included (true/false): ");
							boolean pilot = sc.nextBoolean();

							System.out.print("Enter passenger capacity: ");
							int helicopterPassengers = sc.nextInt();

							vehicle = new Helicopter(
									id, brand, model, rate, true,
									range, pilot, helicopterPassengers);

							break;

						default:

							System.out.println("Invalid vehicle type.");
							vehicle = null;
					}

					if (vehicle != null) {
						system.addVehicle(vehicle);
						System.out.println("Vehicle added successfully.");
					}

					break;
				}

				case 2: {

					System.out.print("Enter customer ID: ");
					int id = sc.nextInt();
					sc.nextLine();

					if (system.findCustomer(id) != null) {
						System.out.println("Customer already exists.");
						break;
					}

					System.out.print("Enter name: ");
					String name = sc.nextLine();

					System.out.print("Enter surname: ");
					String surname = sc.nextLine();

					System.out.print("Enter phone: ");
					String phone = sc.nextLine();

					System.out.print("Enter license number: ");
					String license = sc.nextLine();

					System.out.print("Enter email: ");
					String email = sc.nextLine();

					Customer customer = new Customer(
							id, name, surname, phone, license, email);

					system.addCustomer(customer);

					System.out.println("Customer added successfully.");

					break;
				}

				case 3:

					system.displayAvailableVehicles();
					break;

				case 4:

					system.displayCustomers();
					break;

				case 5: {

					system.displayCustomers();

					System.out.print("Enter customer ID: ");
					int customerId = sc.nextInt();

					Customer customer = system.findCustomer(customerId);

					if (customer == null) {
						System.out.println("Customer not found.");
						break;
					}

					system.displayAvailableVehicles();

					System.out.print("Enter vehicle ID: ");
					int vehicleId = sc.nextInt();
					sc.nextLine();

					Vehicle vehicle = system.findVehicle(vehicleId);

					if (vehicle == null || !vehicle.isAvailable()) {
						System.out.println("Vehicle is not available.");
						break;
					}

					try {

						System.out.print("Enter start date (YYYY-MM-DD): ");
						LocalDate startDate = LocalDate.parse(sc.nextLine());

						System.out.print("Enter end date (YYYY-MM-DD): ");
						LocalDate endDate = LocalDate.parse(sc.nextLine());

						if (!endDate.isAfter(startDate)) {
							System.out.println("Invalid rental dates.");
							break;
						}

						RentalService rentalService = new RentalService(1, "Standard Rental", "Standard vehicle rental",
								0.0, 1);

						System.out.print("Enter reservation ID: ");
						int reservationId = sc.nextInt();
						sc.nextLine();

						Reservation reservation = new Reservation(reservationId, customer, vehicle, rentalService,
								startDate, endDate);

						if (system.addReservation(reservation)) {

							System.out.println("Reservation created successfully.");

							System.out.println(
									"Reservation ID: " +
											reservation.getReservationId());

							System.out.printf(
									"Total cost: %.2f%n",
									reservation.calculateTotal());

						} else {

							System.out.println("Reservation failed.");
						}

					} catch (java.time.format.DateTimeParseException e) {

						System.out.println("Invalid date format.");
					}

					break;
				}

				case 6:

					system.displayReservations();
					break;

				case 7: {

					System.out.print("Enter reservation ID: ");
					int id = sc.nextInt();

					system.cancelReservation(id);

					break;
				}

				case 8:

					System.out.println("Exiting the system...");
					break;

				default:

					System.out.println("Invalid choice.");
			}

		} while (choice != 8);

		sc.close();
	}
}