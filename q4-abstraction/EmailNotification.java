/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 4 (abstraction-EmailNotification) */
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
       if (r == null) { 
        return false; 
    } 
    int atIndex = r.indexOf('@'); 
    return atIndex > 0 && r.indexOf('.', atIndex) > atIndex + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SCHEDULED Email] To: %s at %s | Msg: \"%s\"",
                getRecipient(), dateTime, getMessage());
    }
}
