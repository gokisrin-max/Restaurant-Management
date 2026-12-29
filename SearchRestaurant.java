import java.util.List;
public class SearchRestaurant {
    private final FileRepository repo = new FileRepository();
    public void search(String keyword) {
        List<Restaurant> restaurants = repo.load();
        boolean found = false;
        for (Restaurant r : restaurants) {
            if (r.getName().toLowerCase().contains(keyword.toLowerCase())|| 		 r.getLocation().toLowerCase() .contains(keyword.toLowerCase())|| r.getCuisine().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Restaurant not found.");
        }
    }
}
