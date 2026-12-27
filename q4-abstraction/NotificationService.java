/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 4 (abstraction-NotificationService) */
 import java.util.ArrayList; 
 import java.util.List; 
 
 public class NotificationService { 
    private List<Notification> notifications = new ArrayList<>(); 

  public void add(Notification n) {
     if (n != null) { 
        notifications.add(n); 
    } 
} 

public double sendAll() { 
    double totalCost = 0.0; 
    for (Notification n : notifications) { 
        System.out.println(n.send()); 
        if (n.isValidRecipient()) { 
            totalCost += n.getCost(); 
        } 
    } 
    return totalCost; 
} 

public void scheduleAll(String dateTime) { 
    for (Notification n : notifications) { 
        if (n.isValidRecipient() && n instanceof Schedulable s) { 
            System.out.println(s.schedule(dateTime)); 
        } 
    } 
} 

} 
 

