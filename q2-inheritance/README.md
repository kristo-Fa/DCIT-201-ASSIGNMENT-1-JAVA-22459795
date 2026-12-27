/*Gyewohene Kristo-Fa Osei 
22459795
https://github.com/kristo-Fa/DCIT-201-ASSIGNMENT-1-JAVA-22459795.git 
compiled by running 
cd q2-inheritance 
javac *.java 
java VehicleTest 
cd ..

Output
QUESTION 2: VEHICLE INHERITANCE TEST  
Vehicle: Trotro Details: Reg: GR-1234-24 | Capacity: 15 | Base Fare: GHS 5.00 | Route: Madina - Circle Fare for 20.0 km: GHS 21.00 

Vehicle: Taxi Details: Reg: GS-5678-23 | Capacity: 4 | Base Fare: GHS 10.00 | A/C: Yes Fare for 20.0 km: GHS 48.00  

Vehicle: IntercityBus Details: Reg: GT-9012-22 | Capacity: 50 | Base Fare: GHS 30.00 | Company: STC Transit Fare for 20.0 km: GHS 60.00 

Vehicle: VipBus Details: Reg: GX-3456-24 | Capacity: 45 | Base Fare: GHS 40.00 | Company: VIP Jeoun | Wi-Fi: Available Fare for 20.0 km: GHS 105.00 


VEHICLE(Vehicle (Superclass) 
       / | \
Trotro Taxi IntercityBus | 
                |
                 VipBus (Subclass)
   getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle public String getRegistrationNumber() {    
In the Vehicle superclass, getRegistrationNumber() is explicitly declared with the final keyword (public final String getRegistrationNumber()) In Java, a final method cannot be overridden by any derived subclass, ensuring that vehicle identification behavior remains unalterable across the entire class hierarchy.           
Used ai tools to rectify why i had some red lines in my code.