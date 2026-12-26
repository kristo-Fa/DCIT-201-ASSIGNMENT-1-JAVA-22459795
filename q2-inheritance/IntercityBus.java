/*Gyewohene Kristo-Fa Osei
22459795
Question 2 (inheritance-IntercityBus) */
public class IntercityBus extends Vehicle { 
    private String company; 
    
    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) { 
        super(registrationNumber, capacity, baseFare); 
        this.company = company; 
    } 
    
    public String getCompany() { 
        return company; 
    } 
    @Override
    public String getDetails() {
         return super.getDetails() + " | Company: " + company;
         } 
}
    

