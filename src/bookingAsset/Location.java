package bookingAsset;

public class Location {
    String pincode;
    String street;
    String city;

    public Location(String pincode, String street, String city) {
        this.pincode = pincode;
        this.street = street;
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "Location{" +
                "pincode='" + pincode + '\'' +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
