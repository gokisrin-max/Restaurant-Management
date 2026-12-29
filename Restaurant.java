import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
public class Restaurant implements Serializable {
    private static final long serialVersionUID = 1L;
    private int restaurantId;
    private String name;
    private String location;
    private String cuisine;
    private String openingHours;
    private String phone;
    public Restaurant() {
    }
    public Restaurant(int id, String name, String location, String cuisine, String hours, String phone) {
        this.restaurantId = id;
        setName(name);
        setLocation(location);
        setCuisine(cuisine);
        setOpeningHours(hours);
        setPhone(phone);
    }
    public int getRestaurantId() {
        return restaurantId;
    }
    public String getName() {
        return name;
    }
    public String getLocation() {
        return location;
    }
    public String getCuisine() {
        return cuisine;
    }
    public String getOpeningHours() {
        return openingHours;
    }
    public String getPhone() {
        return phone;
    }
    public void setName(String name) {
        if (name == null ||
            !name.trim().matches("[a-zA-Z]+( +[a-zA-Z]+)*")) {
            throw new IllegalArgumentException(
                "Name must contain only letters and spaces.");
        }
        this.name = name.trim();
    }
    public void setLocation(String location) {
        if (location == null ||
            !location.trim().matches("[a-zA-Z]+( +[a-zA-Z]+)*")) {
            throw new IllegalArgumentException(
                "Location must contain only letters and spaces.");
        }
        this.location = location.trim();
    }
    public void setCuisine(String cuisine) {
        if (cuisine == null ||
            !cuisine.trim().matches("[a-zA-Z]+( +[a-zA-Z]+)*")) {
            throw new IllegalArgumentException(
                "Cuisine must contain only letters and spaces.");
        }
        this.cuisine = cuisine.trim();
    }
    public void setOpeningHours(String hours) {
        if (hours == null ||
            !hours.trim().matches(
                "\\d{2}:\\d{2}\\s*-\\s*\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException(
                "Enter opening hours in HH:mm - HH:mm format.");
        }
        String[] times = hours.trim().split("\\s*-\\s*");
        try {
            LocalTime.parse(times[0]);
            LocalTime.parse(times[1]);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                "Enter valid opening and closing times.");
        }
        this.openingHours = times[0] + " - " + times[1];
    }
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                "Phone number must contain exactly 10 digits.");
        }
        this.phone = phone;
    }
    public String toString() {
        return "\nRestaurant ID: " + restaurantId + "\nName: " + name + "\nLocation: " + location
                + "\nCuisine: " + cuisine
                + "\nOpening Hours: " + openingHours
                + "\nPhone Number: " + phone;
    }
}