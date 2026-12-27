public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet amaWallet = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwameWallet = new MoMoWallet("Kwame Boateng", "0209876567", "4321");

        // 1. Valid deposit
        System.out.println("Valid deposit (6000): " + amaWallet.deposit(6000.0));

        // 2. Invalid deposit
        System.out.println("Invalid deposit (-50): " + amaWallet.deposit(-50.0));

        // 3. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN (200): " + amaWallet.withdraw(200.0, "0000"));

        // 4. Successful withdrawal
        System.out.println("Withdraw valid (1000): " + amaWallet.withdraw(1000.0, "1234"));

        // 5. Transfer between wallets (counts toward daily limit: 1000 + 2500 = 3500)
        System.out.println("Transfer Ama -> Kwame (2500): " + amaWallet.transfer(kwameWallet, 2500.0, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdraw > balance (99999): " + amaWallet.withdraw(99999.0, "1234"));

        // 7. Withdrawal that breaks the daily limit (3500 + 2000 = 5500 > 5000)
        System.out.println("Withdraw > daily limit (2000): " + amaWallet.withdraw(2000.0, "1234"));

        // 8. PIN change
        System.out.println("Change PIN (1234 -> 9876): " + amaWallet.changePin("1234", "9876"));
        System.out.println("Withdraw with new PIN (500): " + amaWallet.withdraw(500.0, "9876"));

        // 9. Invalid phone number caught by constructor
        try {
            new MoMoWallet("Kojo Mensah", "1241234567", "1111");
            System.out.println("ERROR: Invalid phone number was accepted.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught invalid phone number: " + ex.getMessage());
        }

        // Final wallet states
        System.out.println("\n--- Final Wallets ---");
        System.out.println(amaWallet + " | Transactions: " + amaWallet.getTransactionCount());
        System.out.println(kwameWallet + " | Transactions: " + kwameWallet.getTransactionCount());
    }
}