public class Address {
    private String street;
    private String houseNumber;
    private String postalCode;
    private String city;
    private String country;

    public Address(String street, String houseNumber, String postalCode,
                   String city, String country) {
        // TODO: Set all address fields.
    }

    public String getStreet() {
        // TODO: Return the street.
        return null;
    }

    public String getHouseNumber() {
        // TODO: Return the house number.
        return null;
    }

    public String getPostalCode() {
        // TODO: Return the postal code.
        return null;
    }

    public String getCity() {
        // TODO: Return the city.
        return null;
    }

    public String getCountry() {
        // TODO: Return the country.
        return null;
    }

    public String toString() {
        // TODO: Join the address fields and return the required format.
        return super.toString();
    }

    public static void main(String[] args) {
        Address address = new Address(
            "Main Street",
            "42",
            "12345",
            "Berlin",
            "Germany"
        );

        System.out.println(address);
    }
}
