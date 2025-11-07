import java.util.*;

public class Vehicle {
    String vehicleNumber;
    String vehicleType;
    boolean isVIP;
    List<Journey> journeys;

    public Vehicle(String vehicleNumber, String vehicleType, boolean isVIP) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.isVIP = isVIP;
        this.journeys = new ArrayList<Journey>();
    }

    public void addJourney(Journey journey) {
        journeys.add(journey);
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public boolean isVIP() {
        return isVIP;
    }

    // Display vehicle history and totals
    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Type: " + vehicleType + ", VIP: " + isVIP);
        int totalPaid = 0;
        if (journeys.isEmpty()) {
            System.out.println("  No journeys yet.");
        } else {
            for (Journey j : journeys) {
                System.out.println("  Journey: " + j.getStartPoint() + " -> " + j.getEndPoint());
                System.out.println("    Tolls Passed: " + j.getTollsPassed());
                System.out.println("    Amount Paid: " + j.getAmountPaid());
                totalPaid += j.getAmountPaid();
            }
        }
        System.out.println("Total Amount Paid by Vehicle: " + totalPaid);
        System.out.println();
    }
}
