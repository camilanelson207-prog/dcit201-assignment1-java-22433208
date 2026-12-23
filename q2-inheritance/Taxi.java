// Camila Awurakua Nelson
// 2243308
// Question 2: Inheritance

public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String registrationNumber, int capacity, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned == true) {
            fare = fare * 0.20;
        }
        return fare;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | A/C :    " + (airConditioned ? "Yes" : "No");
    }

}
