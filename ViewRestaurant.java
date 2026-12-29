import java.util.List;
public class ViewRestaurant {
    private final FileRepository repo = new FileRepository();
    public void view() {
        List<Restaurant> restaurants = repo.load();
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }
        for (Restaurant r : restaurants) {
            System.out.println(r);
        }
    }
}