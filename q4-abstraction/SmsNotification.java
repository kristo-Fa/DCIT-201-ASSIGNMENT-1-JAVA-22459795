/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 4 (abstraction-SmsNotification) */

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        String msg = getMessage();
        if (msg == null || msg.isEmpty()) {
            return 0.0;
        }
        int segments = (int) Math.ceil((double) msg.length() / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SCHEDULED SMS] To: %s at %s | Msg: \"%s\"",
                getRecipient(), dateTime, getMessage());
    }
}

