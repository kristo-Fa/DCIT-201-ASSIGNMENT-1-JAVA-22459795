/*Gyewohene Kristo-Fa Osei 
22459795
https://github.com/kristo-Fa/DCIT-201-ASSIGNMENT-1-JAVA-22459795.git 
compiled by running

cd q1-encapsulation
javac *.java
java WalletTest
cd ..

Output
Initial Wallet 1:Phanuel Adotse  (024512367): GHS 0.00 Initial Wallet 2: Kofi Osei (055543568): GHS 0.00 Testing Invalid Deposit (-50): false Testing Valid Deposit (2000 to Wallet 1): true Testing Valid Deposit (1000 to Wallet 2): true Wallet 1 Balance: GHS 2000.00 Testing Withdrawal (Wrong PIN 0000): false Testing Successful Withdrawal (300 with correct PIN 1234): true Wallet 1 Balance after withdrawal: GHS 1700.00 Testing Transfer (500 from Wallet 1 to Wallet 2): true Wallet 1 Balance after transfer: GHS 1200.00 Wallet 2 Balance after transfer: GHS 1500.00 Testing Withdrawal Exceeding Balance (5000): false Testing Withdrawal Exceeding Daily Limit (4800, already withdrew 300+500=800 today): false Testing PIN Change (wrong old PIN): false Testing PIN Change (valid 1234 ; 5678): true Testing Withdrawal with New PIN (100): true Attempting to create wallet with invalid phone number (12345)... Caught Expected Exception: Phone number must be exactly 10 digits starting with 0. === FINAL WALLET STATES === Wallet 1: Phanuel Adotse  (024567): GHS 11100.00 Wallet 1 Total Transactions: 4 Wallet 2: Kofi Osei (055543): GHS 1500.00 Wallet 2 Total Transactions: 2
 
Used ai tools to rectify why i had some red lines in my code.

 No setBalance(): Encapsulation hides internal implementation details and protects data fields from unauthorized external modification. Providing a setBalance() setter would allow external code to arbitrarily alter account funds (e.g. setting balance to a negative number), bypassing core business rules such as deposit validation, withdrawal authorization, daily limit checking (DAILY_LIMIT = 5000.0), and transaction counting.
No getPin(): Exposing secret credentials via a getter creates a critical security vulnerability. External code should only verify a candidate PIN through controlled authentication operations (such as withdraw()or changePin()) rather than retrieving the raw secret string.

 If balance were public, data field encapsulation would be lost. Any external class could bypass method validation routines and directly modify account balances (e.g. wallet.balance = -99999), corrupting account integrity and rendering transaction tracking entirely unreliable.








*/