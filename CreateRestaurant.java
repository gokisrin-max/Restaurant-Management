import java.util.List;

public class CreateRestaurant {

    private final FileRepository repo = new FileRepository();

    // Check whether the restaurant ID already exists
    public boolean exists(int id) {

        List<Restaurant> restaurants = repo.load();

        for (Restaurant r : restaurants) {
            if (r.getRestaurantId() == id) {
                return true;
            }
        }

        return false;
    }

    // Register a new restaurant
    public void create(Restaurant restaurant) {

        List<Restaurant> restaurants = repo.load();

        for (Restaurant r : restaurants) {
            if (r.getRestaurantId() == restaurant.getRestaurantId()) {
                System.out.println("Restaurant ID already registered.");
                return;
            }
        }

        restaurants.add(restaurant);
        repo.save(restaurants);

        System.out.println("Restaurant registered successfully.");
    }
}