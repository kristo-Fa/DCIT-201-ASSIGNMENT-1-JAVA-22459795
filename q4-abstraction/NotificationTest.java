/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 4 (abstraction-NotificationService) */
  public class NotificationTest { 
    public static void main(String[] args) { 
        System.out.println(" QUESTION 4: STUDENT NOTIFICATION ABSTRACTION TEST "); 
        
         NotificationService service = new NotificationService();
         service.add(new SmsNotification("0241234567", "Your DCIT201 class is at 9 AM."));

         String longMessage = "Dear Student, this is a very long reminder notice regarding the upcoming semester examinations for DCIT 201. Please ensure that all your laboratory submissions and project tasks are uploaded before the specified deadline to avoid any penalization."; 
         service.add(new SmsNotification("0559876543", longMessage));

         service.add(new SmsNotification("12345", "Invalid phone test message."));

         service.add(new EmailNotification("student@st.ug.edu.gh", "Your grade has been published."));

         service.add(new EmailNotification("bademail@domain", "Invalid email test message."));

         service.add(new PushNotification("tok_device_12345678", "New announcement posted."));

         service.add(new PushNotification("short_tok", "Invalid push test message."));

         System.out.println("SENDING ALL NOTIFICATIONS ");
                 double totalCost = service.sendAll();
                 
                 System.out.printf("TOTAL NOTIFICATION COST: GHS %.2f\n\n", totalCost);
         
                 System.out.println(" SCHEDULING ALL SCHEDULABLE NOTIFICATIONS ");
                 service.scheduleAll("2026-12-31 09:00 AM");
             }
         }
       