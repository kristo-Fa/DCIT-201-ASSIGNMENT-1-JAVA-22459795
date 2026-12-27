/*  Gyewohene Kristo-Fa Osei
    22459795
    Question 4 (abstraction-Notification) */
   public abstract class Notification { 
    private final String recipient; 
    private final String message; 
    
    public Notification(String recipient, String message) { 
        this.recipient = recipient; 
        this.message = message; 
    } 
    
    public String getRecipient() {
         return recipient; 
    } 
    
    public String getMessage() { 
        return message; 
    } 
    public abstract String getChannel(); 
    public abstract boolean isValidRecipient(); 
    public abstract double getCost(); 
    
    public final String send() { if (!isValidRecipient()) { 
        return String.format("[FAILED] Invalid recipient (%s) for %s channel.", recipient, getChannel()); 
    } 
    
    String displayMsg = message; 
    if (message != null && message.length() > 30) {
         displayMsg = message.substring(0, 30) + "..."; 
    } 
    
    return String.format("[SENT via %s] To: %s | Msg: \"%s\" | Cost: GHS %.2f", 
           getChannel(), recipient, displayMsg, getCost()); 
        
        } 
    } 


