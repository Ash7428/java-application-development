package itmo.course.client;

import itmo.course.notification.Observer;

public class Client implements Observer {
    private final String firstName;
    private final String lastName;
    private String address;
    private String passportNumber;

    public Client(String firstName, String lastName, String address, String passportNumber) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }

        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name is required");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.passportNumber = passportNumber;
    }

    public boolean isSuspicious() {
        return address == null || address.isBlank()
                || passportNumber == null || passportNumber.isBlank();
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + firstName + " " + lastName + ": " + message);
    }

    @Override
    public String toString() {
        return "Client{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", suspicious=" + isSuspicious() +
                '}';
    }
}