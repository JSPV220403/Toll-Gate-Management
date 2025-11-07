import java.util.*;

public class Highway {
    private List<Toll> tollPoints;
    private Map<String, Vehicle> vehicleRecords;

    public Highway(List<Toll> tollPoints) {
        this.tollPoints = tollPoints;
        this.vehicleRecords = new HashMap<String, Vehicle>();
    }

    // Get existing vehicle or create new one
    public Vehicle getOrCreateVehicle(String vehicleNumber, String vehicleType, boolean isVIP) {
        if (!vehicleRecords.containsKey(vehicleNumber)) {
            vehicleRecords.put(vehicleNumber, new Vehicle(vehicleNumber, vehicleType, isVIP));
        }
        return vehicleRecords.get(vehicleNumber);
    }

    // Process a journey given a list of toll indices (keeps core logic)
    public void processJourney(String vehicleNumber, String vehicleType, boolean isVIP,
                               String start, String end, List<Integer> tollRoute) {
        Vehicle vehicle = getOrCreateVehicle(vehicleNumber, vehicleType, isVIP);
        int totalAmount = 0;

        for (int tollId : tollRoute) {
            // safe guard: skip invalid tollId
            if (tollId < 0 || tollId >= tollPoints.size()) {
                continue;
            }
            Toll toll = tollPoints.get(tollId);
            int charge = toll.calculateToll(vehicleType, isVIP);
            toll.recordVehicle(vehicleNumber, charge);
            totalAmount += charge;
        }

        Journey journey = new Journey(start, end, tollRoute, totalAmount);
        vehicle.addJourney(journey);

        System.out.println("Journey completed! Vehicle: " + vehicleNumber + " | Total Toll Paid: " + totalAmount);
        System.out.println();
    }

    // Display details for each toll
    public void displayTollDetails() {
        for (Toll toll : tollPoints) {
            toll.displayDetails();
        }
    }

    // Display all vehicle details
    public void displayVehicleDetails() {
        for (Vehicle vehicle : vehicleRecords.values()) {
            vehicle.displayDetails();
        }
    }

    // Build an inclusive route from start to end handling wrap-around.
    // If start <= end: [start, start+1, ..., end]
    // If start > end: [start, start+1, ..., n-1, 0, 1, ..., end]
    public List<Integer> buildRegularRoute(int start, int end) {
        List<Integer> route = new ArrayList<Integer>();
        int n = tollPoints.size();
        if (n == 0) return route;

       

        int i = start;
        while (true) {
            route.add(i);
            if (i == end) break;
            i = (i + 1) % n;
        }
        return route;
    }

    // Find the shortest route between two toll indices considering circular path.
    // Returns a list of toll indices (inclusive)
    public List<Integer> findCircularRoute(int start, int end) {
        int n = tollPoints.size();
        List<Integer> forward = new ArrayList<Integer>();
        List<Integer> backward = new ArrayList<Integer>();

        // forward: move +1 each time
        int i = start;
        while (true) {
            forward.add(i);
            if (i == Math.floorMod(end, n)) break;
            i = (i + 1) % n;
        }

        // backward: move -1 each time
        i = start;
        while (true) {
            backward.add(i);
            if (i == end) break;
            i = (i - 1 + n) % n;
        }

        // Return the shorter route (if equal, return forward)
        if (forward.size() <= backward.size()) {
            return forward;
        } else {
            return backward;
        }
    }

    // Calculate toll summation for a regular route start->end (handles wrap-around)
    public int calculateRegularTollForRoute(int start, int end, String vehicleType, boolean isVIP) {
        List<Integer> route = buildRegularRoute(start, end);
        return calculateTollForRoute(route, vehicleType, isVIP);
    }

    // Calculate toll summation for any provided route (list of toll indices)
    public int calculateTollForRoute(List<Integer> tollRoute, String vehicleType, boolean isVIP) {
        int totalCost = 0;
        for (int tollId : tollRoute) {
            if (tollId < 0 || tollId >= tollPoints.size()) continue;
            Toll toll = tollPoints.get(tollId);
            totalCost += toll.calculateToll(vehicleType, isVIP);
        }
        return totalCost;
    }

    // Expose toll count
    public int getTollCount() {
        return tollPoints.size();
    }
}
