/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 3 (polymorphism-Employee) */
 public class Intern extends Employee { 
    public Intern(String name, String staffId) { 
        super(name, staffId, 1200.0);
    } 
    @Override
    public String getRole() { 
        return "Intern";
     }
}   

