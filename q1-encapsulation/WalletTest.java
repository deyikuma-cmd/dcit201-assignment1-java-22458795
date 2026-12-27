// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two mobile money wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
                "Kofi Asante", "0559876543", "5678"
        );

        // Test 1: Valid deposit
        System.out.println("1. Valid deposit:");
        System.out.println(wallet1.deposit(7000));

        // Test 2: Invalid deposit
        System.out.println("\n2. Invalid deposit:");
        System.out.println(wallet1.deposit(-500));

        // Test 3: Withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with wrong PIN:");
        System.out.println(wallet1.withdraw(500, "0000"));

        // Test 4: Successful withdrawal
        System.out.println("\n4. Successful withdrawal:");
        System.out.println(wallet1.withdraw(1000, "1234"));

        // Test 5: Transfer between wallets
        System.out.println("\n5. Transfer between wallets:");
        System.out.println(wallet1.transfer(wallet2, 1500, "1234"));

        // Test 6: Withdrawal larger than balance
        System.out.println("\n6. Withdrawal larger than balance:");
        System.out.println(wallet1.withdraw(10000, "1234"));

        // Test 7: Withdrawal exceeding daily limit
        System.out.println("\n7. Withdrawal exceeding daily limit:");
        System.out.println(wallet1.withdraw(3000, "1234"));

        // Test 8: Change PIN
        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321"));

        // Test 9: Invalid phone number
        System.out.println("\n9. Invalid phone number:");

        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                    "Test User", "12345", "1111"
            );

            System.out.println(invalidWallet);

        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // Test 10: Display both wallets
        System.out.println("\n10. Final wallet details:");

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Test 11: Transaction counts
        System.out.println("\n11. Transaction counts:");

        System.out.println(
                "Wallet 1 transactions: "
                        + wallet1.getTransactionCount()
        );

        System.out.println(
                "Wallet 2 transactions: "
                        + wallet2.getTransactionCount()
        );
    }
}