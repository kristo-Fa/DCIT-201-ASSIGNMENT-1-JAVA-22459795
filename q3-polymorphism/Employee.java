/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 3 (polymorphism-Employee) */

    
public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary; 
    
public Employee(String name, String staffId, double monthlySalary) {
     this.name = name; 
     this.staffId = staffId; 
     this.monthlySalary = monthlySalary; 
}

public String getName() { 
    return name;
} 
 
public String getStaffId() {
     return staffId;
}

public double getMonthlySalary() {
     return monthlySalary;
} 
public double calculatePay() { 
     return monthlySalary;
}
public String getRole() { 
    return "Salaried"; 
} 

@Override 
public String toString() { 
    return String.format("ID: %s | Name: %-15s | Role: %-10s | Pay: GHS %.2f",
     staffId, name, getRole(), calculatePay()); 
    
  } 
}
