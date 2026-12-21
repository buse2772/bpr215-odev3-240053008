import java.util.Objects;

public class Contact {
    private final String name;
    private final String phone;
    private final String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Contact name cannot be blank.");
        }
        if (phone == null || !isValidPhone(phone)) {
            throw new IllegalArgumentException("Phone must be 10 digits and start with 5: " + phone);
        }
        this.name = name.trim();
        this.phone = phone;
        this.city = (city == null) ? "" : city.trim();
    }

    private boolean isValidPhone(String value) {
        if (value.length() != 10 || value.charAt(0) != '5') {
            return false;
        }
        for (int index = 0; index < value.length(); index++) {
            if (!Character.isDigit(value.charAt(index))) {
                return false;
            }
        }
        return true;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact otherContact)) {
            return false;
        }
        return Objects.equals(this.phone, otherContact.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }

    @Override
    public String toString() {
        return name + " - " + phone + " (" + city + ")";
    }
}