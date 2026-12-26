/*Gyewohene Kristo-Fa Osei
22459795
Question 2 (inheritance-VipBus) */
public class VipBus extends IntercityBus {
     private boolean hasWifi;
     
     public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) { 
        super(registrationNumber, capacity, baseFare, company); 
        this.hasWifi = hasWifi; 
    }
     @Override 
     public double calculateFare(double km) {
         return 1.50 * super.calculateFare(km); 
        } 
        
     @Override
     public String getDetails() {
         return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Available" : "None"); 
        } 
    }
    
    

