//Camila Awurakua Nelson
//22433208
//Question 2: Inheritance


public class VipBus extends  IntercityBus {
    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare,String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }


    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;

    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | WiFi:   " + (hasWifi ? "Yes" : "No");
    }
}
