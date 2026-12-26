/*Gyewohene Kristo-Fa Osei
22459795
Question 2 (inheritance-IntercityBus) */

public class VehicleTest { 
    public static void main(String[] args) { 
        System.out.println("QUESTION 2: VEHICLE INHERITANCE TEST "); 
        Vehicle[] fleet = new Vehicle[] {
             new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"), 
             new Taxi("GS-5678-23", 10.0, true), 
             new IntercityBus("GT-9012-22", 50, 30.0, "STC Transit"), 
             new VipBus("GX-3456-24", 45, 40.0, "VIP Jeoun", true)
        }; 
        double testDistanceKm = 20.0; 
        
        for (Vehicle v : fleet) {
             System.out.println("Vehicle: " + v.getClass().getSimpleName()); 
             System.out.println("Details: " + v.getDetails()); 
             System.out.printf("Fare for %.1f km: GHS %.2f\\n", testDistanceKm, v.calculateFare(testDistanceKm)); 
            }
         } 
        
    }