package itmo.course.client;

public class ClientBuilder {
    private String firstName;
    private String lastName;
    private String address;
    private String passportNumber;

    public ClientBuilder setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public ClientBuilder setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public ClientBuilder setAddress(String address) {
        this.address = address;
        return this;
    }

    public ClientBuilder setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
        return this;
    }

    public Client build() {
        return new Client(firstName, lastName, address, passportNumber);
    }
}