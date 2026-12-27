/*
 Name: Mawu
 Student ID: 22486702
 Q1 - Encapsulation
*/

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Bernard", "0242230454", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Martha", "0547985041", "5678");

        // 1. Valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(6000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(500, "1234"));

        // 5. Transfer between wallets
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 1000, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal above balance: " + wallet1.withdraw(5000, "1234"));

        // 7. Withdrawal that breaks daily limit
        System.out.println("Withdrawal above daily limit: " + wallet1.withdraw(4000, "1234"));

        // 8. Change PIN
        System.out.println("PIN change: " + wallet1.changePin("1234", "4321"));

        // 9. Invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet("John", "123456789", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\nTransaction counts:");
        System.out.println("Bernard: " + wallet1.getTransactionCount());
        System.out.println("Martha: " + wallet2.getTransactionCount());

        // Print both wallets
        System.out.println("\nFinal wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}