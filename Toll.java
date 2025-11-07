import java.util.*;

public class Toll {
    private int tollId;
    private Map<String, Integer> chargesPerVehicleType;
    private List<VehiclePayment> vehiclesPassed;
    private int totalRevenue;

    public Toll(int tollId, Map<String, Integer> chargesPerVehicleType) {
        this.tollId = tollId;
        // make a shallow copy to be safe
        this.chargesPerVehicleType = new HashMap<String, Integer>(chargesPerVehicleType);
        this.vehiclesPassed = new ArrayList<VehiclePayment>();
        this.totalRevenue = 0;
    }

    // Return the base charge for a vehicle type (no VIP applied here)
    public int getBaseCharge(String vehicleType) {
        return chargesPerVehicleType.containsKey(vehicleType) ? chargesPerVehicleType.get(vehicleType) : 0;
    }

    // Calculate toll with VIP discount applied (20% off for VIP)
    public int calculateToll(String vehicleType, boolean isVIP) {
        int charge = getBaseCharge(vehicleType);
        if (isVIP) {
            // 20% discount -> pay 80%
            charge = charge - (charge / 5); // same as charge * 80 / 100
        }
        return charge;
    }

    // Record a vehicle passing this toll and add to revenue
    public void recordVehicle(String vehicleNumber, int charge) {
        vehiclesPassed.add(new VehiclePayment(vehicleNumber, charge));
        totalRevenue += charge;
    }

    public int getTollId() {
        return tollId;
    }

    public int getTotalRevenue() {
        return totalRevenue;
    }

    // Display basic details about vehicles passed and revenue
    public void displayDetails() {
        System.out.println("Toll ID: " + tollId);
        System.out.println("Vehicles Passed:");
        for (VehiclePayment vp : vehiclesPassed) {
            System.out.println("  Vehicle: " + vp.getVehicleNumber() + ", Paid: " + vp.getAmountPaid());
        }
        System.out.println("Total Revenue: " + totalRevenue);
        System.out.println();
    }
}
