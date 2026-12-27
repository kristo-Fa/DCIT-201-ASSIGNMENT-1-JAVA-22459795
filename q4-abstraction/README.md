/*Gyewohene Kristo-Fa Osei 
22459795
https://github.com/kristo-Fa/DCIT-201-ASSIGNMENT-1-JAVA-22459795.git 
compiled by running
cd q4-abstraction
 javac *.java 
 java NotificationTest 
 cd ..

OUTPUT
 QUESTION 4: STUDENT NOTIFICATION ABSTRACTION TEST
 SENDING ALL NOTIFICATIONS 
  [SENT via SMS] To: 0241234567 | Msg: "Your DCIT201 class is at 9 AM..." | Cost: GHS 0.05 
  [SENT via SMS] To: 0559876543 | Msg: "Dear Student, this is a very l..." | Cost: GHS 0.10 
  [FAILED] Invalid recipient (12345) for SMS channel. [SENT via Email] To: student@st.ug.edu.gh | Msg: "Your grade has been published...." | Cost: GHS 0.00 
  [FAILED] Invalid recipient (bademail@domain) for Email channel. 
  [SENT via Push] To: tok_device_12345678 | Msg: "New announcement posted..." | Cost: GHS 0.00 
  [FAILED] Invalid recipient (short_tok) for Push channel. -
   TOTAL NOTIFICATION COST: GHS 0.15 
    SCHEDULING ALL SCHEDULABLE NOTIFICATIONS 
     [SCHEDULED SMS] To: 0241234567 at 2026-12-31 09:00 AM | Msg: "Your DCIT201 class is at 9 AM." [SCHEDULED SMS] To: 0559876543 at 2026-12-31 09:00 AM | Msg: "Dear Student, this is a very long reminder notice regarding the upcoming semester examinations for DCIT 201. Please ensure that all your laboratory submissions and project tasks are uploaded before the specified deadline to avoid any penalization." 
     [SCHEDULED Email] To: student@st.ug.edu.gh at 2026-12-31 09:00 AM | Msg: "Your grade has been published."

Used ai tools to rectify why i had some red lines in my code.

Attempting to instantiate  new Notification(...)in main():
  Compiler Error Output


NotificationTest.java:10: error: Notification iS abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Test message");

Notification is declared as an abstract class (public abstract class Notification). In Java, abstract classes represent incomplete conceptual blueprints designed specifically to be extended by concrete subclasses (SmsNotification, EmailNotification, PushNotification) and cannot be instantiated directly using the new operator.
Abstract Class (Notification): Expresses an "is-a" relationship. It provides shared state (commonprivate final recipient and message fields), constructor initialization, and concrete shared logic (send()) alongside abstract channel methods (getChannel(), isValidRecipient(), getCost()).

Interface (Schedulable): Expresses a "can-do" contract (a behavioral capability). Schedulable defines a single method contract (schedule(String dateTime)) that can be implemented by unrelated notification channels (like SMS and Email) while allowing non-schedulable channels (such as PushNotification) to omit it.