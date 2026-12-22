//Camila Awurakua Nelson
//2243308
// Question 2: Inheritance

public class VehicleTest {
     public static void main(String[] args) {
         Vehicle[] vehicles = {
             new Trotro("CR-4328-20",15, 5.0,"Tema-Ashaiman"),
             new Taxi("GR-7612-26",5,120.0,true),
             new IntercityBus("EA-1254-23",40,180.0, "STC"),
             new VipBus("GR-4020-26",70,3450.0,"VVIP",true),
         };

         double km = 20;

         for(Vehicle v : vehicles){
             System.out.println(v.getDetails());
             System.out.println("Fare: GHS   " + v.calculateFare(km));
             System.out.println();
         }

    }
}
