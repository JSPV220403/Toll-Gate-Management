import java.util.*;

public class TollPaymentSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize tolls (simple maps)
        List<Toll> tollPoints = new ArrayList<Toll>();
        Map<String, Integer> toll0 = new HashMap<String, Integer>();
        toll0.put("Car", 50);
        toll0.put("Bike", 20);
        toll0.put("Truck", 100);

        Map<String, Integer> toll1 = new HashMap<String, Integer>();
        toll1.put("Car", 60);
        toll1.put("Bike", 25);
        toll1.put("Truck", 120);

        Map<String, Integer> toll2 = new HashMap<String, Integer>();
        toll2.put("Car", 70);
        toll2.put("Bike", 30);
        toll2.put("Truck", 150);

        tollPoints.add(new Toll(0, toll0));
        tollPoints.add(new Toll(1, toll1));
        tollPoints.add(new Toll(2, toll2));

        Highway highway = new Highway(tollPoints);

        while (true) {
            System.out.println("1. Process Journey");
            System.out.println("2. Display Toll Details");
            System.out.println("3. Display Vehicle Details");
            System.out.println("4. Find Shortest Route and Calculate Toll");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNumber = scanner.nextLine().trim();

                    System.out.print("Enter Vehicle Type (Car, Bike, Truck): ");
                    String vehicleType = scanner.nextLine().trim();

                    System.out.print("Are you a VIP? (true/false): ");
                    boolean isVIP = Boolean.parseBoolean(scanner.nextLine().trim());

                    System.out.print("Enter Start Point index (0 to " + (highway.getTollCount()-1) + "): ");
                    int start = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Enter End Point index (0 to " + (highway.getTollCount()-1) + "): ");
                    int end = Integer.parseInt(scanner.nextLine().trim());

                    // Build the regular (non-shortest) route from start to end inclusive (wrap-around handled)
                    List<Integer> tollRoute = highway.buildRegularRoute(start, end);

                    // Calculate total for this route (just for display; processJourney will also compute while recording)
                    int regularToll = highway.calculateTollForRoute(tollRoute, vehicleType, isVIP);
                    System.out.println("Calculated Toll for chosen route: " + regularToll);

                    // Process and record the journey
                    highway.processJourney(vehicleNumber, vehicleType, isVIP, String.valueOf(start), String.valueOf(end), tollRoute);
                    break;

                case 2:
                    highway.displayTollDetails();
                    break;

                case 3:
                    highway.displayVehicleDetails();
                    break;

                case 4:
                    System.out.print("Enter Start index: ");
                    int cs = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Enter End index: ");
                    int ce = Integer.parseInt(scanner.nextLine().trim());

                    List<Integer> shortest = highway.findCircularRoute(cs, ce);
                    System.out.println("Shortest Route Tolls (indices): " + shortest);

                    System.out.print("Enter Vehicle Type (Car, Bike, Truck): ");
                    String vt = scanner.nextLine().trim();
                    System.out.print("Are you a VIP? (true/false): ");
                    boolean vip = Boolean.parseBoolean(scanner.nextLine().trim());

                    int totalCostCircular = highway.calculateTollForRoute(shortest, vt, vip);
                    System.out.println("Total Toll Cost for Circular Route: " + totalCostCircular);
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
