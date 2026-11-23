
public class Person {

    protected int personId;
    protected String name;
    protected String surname;
    protected String phone;

    public Person(int personId, String name, String surname, String phone) {
        this.personId = personId;
        this.name = name;
        this.surname = surname;
        this.phone = phone;
    }

    public int getPersonId() {
        return personId;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String getFullName() {
        return name + " " + surname;
    }

    @Override
    public String toString() {
        return "ID: " + personId + " | " + getFullName() + " | Phone: " + phone;
    }
}