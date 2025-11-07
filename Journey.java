import java.util.*;

public class Journey {
    String startPoint;
    String endPoint;
    List<Integer> tollsPassed; // list of toll indices (keeps core logic)
    int amountPaid;

    public Journey(String startPoint, String endPoint, List<Integer> tollsPassed, int amountPaid) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        // store a copy to avoid external modification
        this.tollsPassed = new ArrayList<Integer>(tollsPassed);
        this.amountPaid = amountPaid;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public List<Integer> getTollsPassed() {
        return new ArrayList<Integer>(tollsPassed);
    }

    public int getAmountPaid() {
        return amountPaid;
    }
}
