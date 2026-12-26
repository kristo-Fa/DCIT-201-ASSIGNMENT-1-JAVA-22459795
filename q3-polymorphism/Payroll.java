/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 3 (polymorphism-Payroll) */
   public class Payroll { 
    
    public static double totalPayroll(Employee[] staff) { 
        double total = 0.0; 
        for (Employee e : staff) { 
            total += e.calculatePay(); 
        } 
        return total; 
    } 
    
    public static double calculateBonus(Employee e) {
         return e.calculatePay() * 0.10; 
        } 
    public static double calculateBonus(Employee e, double percent) { 
        return e.calculatePay() * (percent / 100.0); 
    }  
    public static String describe(Employee e) { 
        if (e instanceof HourlyEmployee h) { 
            return String.format("%s (%s) is an Hourly Employee who worked %.1f hours.", 
            h.getName(), h.getStaffId(), h.getHoursWorked()); 
        } else if (e instanceof CommissionEmployee c) { 
            return String.format("%s (%s) is a Commission Employee who made GHS %.2f in sales.", c.getName(), c.getStaffId(), c.getSalesTotal()); 
        } else if (e instanceof Intern i) { 
            return String.format("%s (%s) is an Intern receiving a fixed stipend of GHS %.2f.", i.getName(), i.getStaffId(), i.calculatePay()); 
        } else { 
            return String.format("%s (%s) is a Salaried Employee on a fixed monthly salary of GHS %.2f.", e.getName(), e.getStaffId(), e.calculatePay()); 
        } 
    } 
}
