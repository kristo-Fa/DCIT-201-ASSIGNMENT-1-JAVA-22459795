/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 3 (polymorphism-Employee) */
  public class PayrollTest { 
    public static void main(String[] args) {
         System.out.println(" QUESTION 3: STAFF PAYROLL POLYMORPHISM TEST "); 
         Employee[] staff = new Employee[] { 
            new Employee("Kwame Appiah", "EMP-001", 4500.0),
            new HourlyEmployee("Abena Osei", "EMP-002", 25.0, 180.0), 
            new CommissionEmployee("Yaw Mensah", "EMP-003", 2000.0, 35000.0, 0.08),
            new Intern("Esi Boakye", "INT-004") 
        }; 
        System.out.println("--- ALL STAFF MEMBERS ---"); 
        for (Employee e : staff) { 
            System.out.println(e); 
        } 
        System.out.println(); 
        System.out.printf("TOTAL DEPARTMENT PAYROLL: GHS %.2f\\n\\n", Payroll.totalPayroll(staff)); 
        System.out.println(" TESTING OVERLOADED BONUS METHODS (for Yaw Mensah) "); 
        Employee salesStaff = staff[2]; 
        System.out.printf("Default Bonus (10%%): GHS %.2f\\n", Payroll.calculateBonus(salesStaff)); 
        System.out.printf("Custom Bonus (15%%): GHS %.2f\\n\\n", Payroll.calculateBonus(salesStaff, 15.0)); 
        System.out.println(" EMPLOYEE DESCRIPTIONS (PATTERN MATCHING INSTANCEOF) "); 
        for (Employee e : staff) { 
            System.out.println(Payroll.describe(e)); 
        } 
    }  
  }
