
public class Customer extends Person {

    private String licenseNumber;
    private String email;

    public Customer(int personId, String name, String surname, String phone,
                    String licenseNumber, String email) {
        super(personId, name, surname, phone);
        this.licenseNumber = licenseNumber;
        this.email = email;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String viewRentalHistory() {
        return "Rental history of " + getFullName();
    }

    @Override
    public String toString() {
        return "Customer -> " + super.toString()
                + " | License: " + licenseNumber + " | Email: " + email;
    }
}