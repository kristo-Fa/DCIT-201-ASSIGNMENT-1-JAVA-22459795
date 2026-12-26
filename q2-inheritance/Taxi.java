/*Gyewohene Kristo-Fa Osei
22459795
Question 2 (inheritance-Taxi) */
public class Taxi extends Vehicle {
     private boolean airConditioned;
     
    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) { 
        super(registrationNumber, 4, baseFare); 
        this.airConditioned = airConditioned; 
    } 

    @Override
    public double calculateFare(double km) { 
        double standardFare = super.calculateFare(km); 
        return airConditioned ? standardFare * 1.20 : standardFare; 
    } 

    @Override
    public String getDetails() { 
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No"); 
    } 
}