import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CreateRestaurant create = new CreateRestaurant();
        ViewRestaurant view = new ViewRestaurant();
        SearchRestaurant search = new SearchRestaurant();
        UpdateRestaurant update = new UpdateRestaurant();
        RemoveRestaurant remove = new RemoveRestaurant();

        while (true) {

            System.out.println("\n********** DineDash **********");
            System.out.println("Restaurant Management System");
            System.out.println("1. Register Restaurant");
            System.out.println("2. View Restaurants");
            System.out.println("3. Search Restaurant");
            System.out.println("4. Update Restaurant");
            System.out.println("5. Remove Restaurant");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid choice.");
                continue;
            }

            int id;
            String name, location, cuisine, hours, phone;

            switch (choice) {

                case 1:
                    System.out.print("Enter restaurant ID: ");
                    id = readInt(sc);

                    // Check ID before asking for other details
                    if (create.exists(id)) {
                        System.out.println("Restaurant ID already registered.");
                        break;
                    }

                    System.out.print("Enter restaurant name: ");
                    name = sc.nextLine();

                    System.out.print("Enter location: ");
                    location = sc.nextLine();

                    System.out.print("Enter cuisine: ");
                    cuisine = sc.nextLine();

                    System.out.print("Enter opening hours: ");
                    hours = sc.nextLine();

                    System.out.print("Enter phone number: ");
                    phone = sc.nextLine();

                    Restaurant restaurant = new Restaurant(
                            id, name, location, cuisine, hours, phone
                    );

                    create.create(restaurant);
                    break;

                case 2:
                    view.view();
                    break;

                case 3:
                    System.out.print("Enter name, location, or cuisine: ");
                    search.search(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter restaurant ID to update: ");
                    id = readInt(sc);

                    // Check ID before asking for other details
                    if (!update.exists(id)) {
                        System.out.println("Restaurant ID does not exist.");
                        break;
                    }

                    System.out.print("Enter new name: ");
                    name = sc.nextLine();

                    System.out.print("Enter new location: ");
                    location = sc.nextLine();

                    System.out.print("Enter new cuisine: ");
                    cuisine = sc.nextLine();

                    System.out.print("Enter new opening hours: ");
                    hours = sc.nextLine();

                    System.out.print("Enter new phone number: ");
                    phone = sc.nextLine();

                    update.update(
                            id, name, location, cuisine, hours, phone
                    );
                    break;

                case 5:
                    System.out.print("Enter restaurant ID to remove: ");
                    id = readInt(sc);

                    remove.remove(id);
                    break;

                case 6:
                    System.out.println("Thank you for using DineDash!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }
}