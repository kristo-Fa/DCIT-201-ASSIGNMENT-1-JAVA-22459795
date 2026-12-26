/*Gyewohene Kristo-Fa Osei 
22459795
Question 1 (encapsulation-WalletTest) */
public class WalletTest {
    public static void main(String[] args) { 
        System.out.println("QUESTION 1: MOMOWALLET ENCAPSULATION TEST");
        MoMoWallet wallet1 = new MoMoWallet("Phanuel Adotse", "0241234567", "2211");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Osei", "0559876543", "0011");

       System.out.println("Initial Wallet 1: " + wallet1);
       System.out.println("Initial Wallet 2: " + wallet2); 
       System.out.println();

       System.out.println("Testing Invalid Deposit (-50): " + wallet1.deposit(-50.0)); 
       System.out.println("Testing Valid Deposit (2000 to Wallet 1): " + wallet1.deposit(2000.0)); 
       System.out.println("Testing Valid Deposit (1000 to Wallet 2): " + wallet2.deposit(1000.0));
       System.out.println("Wallet 1 Balance: GHS " + wallet1.getBalance()); 
       System.out.println();

       System.out.println("Testing Withdrawal (Wrong PIN 0000): " + wallet1.withdraw(100.0, "0000"));
        
       System.out.println("Testing Successful Withdrawal (300 with correct PIN 1234): " + wallet1.withdraw(300.0, "1234"));
       System.out.println("Wallet 1 Balance after withdrawal: GHS " + wallet1.getBalance()); 
       System.out.println();

       System.out.println("Testing Transfer (500 from Wallet 1 to Wallet 2): " + wallet1.transfer(wallet2, 500.0, "1234")); 
       System.out.println("Wallet 1 Balance after transfer: GHS " + wallet1.getBalance()); 
       System.out.println("Wallet 2 Balance after transfer: GHS " + wallet2.getBalance());
       System.out.println();

       System.out.println("Testing Withdrawal Exceeding Balance (5000): " + wallet1.withdraw(5000.0, "1234"));
       wallet1.deposit(10000.0);
       System.out.println("Testing Withdrawal Exceeding Daily Limit (4800, already withdrew 300+500=800 today): " + wallet1.withdraw(4800.0, "1234")); 
       System.out.println();

       System.out.println("Testing PIN Change (wrong old PIN): " + wallet1.changePin("9999", "5678"));
       System.out.println("Testing PIN Change (valid 1234 -&gt; 5678): " + wallet1.changePin("1234", "5678")); 
       System.out.println("Testing Withdrawal with New PIN (100): " + wallet1.withdraw(100.0, "5678")); 
       System.out.println();
    
    try {
        System.out.println("Attempting to create wallet with invalid phone number (12345)..."); 
        new MoMoWallet("Bad User", "12345", "1111");
     } catch (IllegalArgumentException e) { 
        System.out.println("Caught Expected Exception: " + e.getMessage()); 
    } 
    System.out.println();
    System.out.println("FINAL WALLET STATES "); 
    System.out.println("Wallet 1: " + wallet1); 
    System.out.println("Wallet 1 Total Transactions: " + wallet1.getTransactionCount());
    System.out.println("Wallet 2: " + wallet2);
    System.out.println("Wallet 2 Total Transactions: " + wallet2.getTransactionCount()); 
    } 
}
    

