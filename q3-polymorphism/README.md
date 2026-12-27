/*Gyewohene Kristo-Fa Osei 
22459795
https://github.com/kristo-Fa/DCIT-201-ASSIGNMENT-1-JAVA-22459795.git 
compiled by running 
cd q3-polymorphism 
javac *.java 
java PayrollTest 
cd ..

OUTPUT
QUESTION 3: STAFF PAYROLL POLYMORPHISM TEST 
 ALL STAFF MEMBERS
  ID: EMP-001 | Name: Kwame Appiah | Role: Salaried | Pay: GHS 4500.00 
  ID: EMP-002 | Name: Abena Osei | Role: Hourly | Pay: GHS 4750.00 
  ID: EMP-003 | Name: Yaw Mensah | Role: Commission | Pay: GHS 4800.00 
  ID: INT-004 | Name: Esi Boakye | Role: Intern | Pay: GHS 1200.00 
  TOTAL DEPARTMENT PAYROLL: GHS 15250.00
  TESTING OVERLOADED BONUS METHODS (for Yaw Mensah)  Default Bonus (10%): GHS 480.00 
  Custom Bonus (15%): GHS 720.00
  
  EMPLOYEE DESCRIPTIONS (PATTERN MATCHING INSTANCEOF) 
   Kwame Appiah (EMP-001) is a Salaried Employee on a fixed monthly salary of GHS 4500.00 
   Abena Osei (EMP-002) is an Hourly Employee who worked 180.0 hours. 
   Yaw Mensah (EMP-003) is a Commission Employee who made GHS 35000.00 in sales. 
   Esi Boakye (INT-004) is an Intern receiving a fixed stipend of GHS 1200.00.


   Used ai tools to rectify why i had some red lines in my code.

   Compile-Time vs Run-Time Polymorphism
Compile-Time Polymorphism (Method Overloading):Demonstrated in Payroll.java by the overloaded static methods calculateBonus(Employee e) and calculateBonus(Employee e, double percent). The compiler determines which method signature to invoke at compile-time based on the argument parameter list.
Run-Time Polymorphism (Method Overriding & Dynamic Binding): Demonstrated when calling e.calculatePay() or e.getRole() inside Employee.toString() or the payroll processing loop.

 Through Dynamic Binding (Late Binding), when a method is invoked on an object reference of type Employee, the Java Virtual Machine (JVM) evaluates the actual object instance residing in memory at runtime rather than relying on the variable's declared reference type. Because HourlyEmployee, CommissionEmployee, and Intern override getRole() and calculatePay(), the JVM dynamically executes the subclass's overridden implementation.