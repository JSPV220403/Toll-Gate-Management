public class VehiclePayment {
    private String vehicleNumber;
    private int amountPaid;

    public VehiclePayment(String vehicleNumber, int amountPaid) {
        this.vehicleNumber = vehicleNumber;
        this.amountPaid = amountPaid;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public int getAmountPaid() {
        return amountPaid;
    }
}
