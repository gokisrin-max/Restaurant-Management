import java.util.List;
public class RemoveRestaurant {
    private final FileRepository repo = new FileRepository();
    public void remove(int id) {
        List<Restaurant> restaurants = repo.load();
        boolean removed = restaurants.removeIf(r -> r.getRestaurantId() == id);
        if (removed) {
            repo.save(restaurants);
            System.out.println("Restaurant removed successfully.");
        } else {
            System.out.println("Restaurant ID does not exist.");
        }
    }
}