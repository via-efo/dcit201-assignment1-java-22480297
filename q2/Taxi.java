
public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String reg, double baseFare, boolean airConditioned) {

        super(reg, 4, baseFare);

        this.airConditioned = airConditioned;
    }

    // Calculate fare
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare + (fare * 0.20);
        }

        return fare;
    }

    // Get details
    @Override
    public String getDetails() {

        return super.getDetails() + " | A/C: " + airConditioned;
    }
}
