
public class Employee extends Person {

    private int employeeId;
    private String position;
    private double salary;

    public Employee(int personId, String name, String surname, String phone,
                    int employeeId, String position, double salary) {
        super(personId, name, surname, phone);
        this.employeeId = employeeId;
        this.position = position;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

   
    public void processReservation(Reservation reservation) {
        reservation.confirmReservation();
    }


    public void cancelReservation(Reservation reservation) {
        reservation.cancelReservation();
    }

    @Override
    public String toString() {
        return "Employee -> " + super.toString()
                + " | Employee ID: " + employeeId + " | Position: " + position
                + " | Salary: " + salary;
    }
}