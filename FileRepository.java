import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class FileRepository {
    private final File myFile = new File("restaurant.dat");
    public void save(List<Restaurant> restaurants) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(myFile))) {
            oos.writeObject(restaurants);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    public List<Restaurant> load() {
        if (!myFile.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(myFile))) {
            return (List<Restaurant>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}