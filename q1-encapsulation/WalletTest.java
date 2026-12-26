// Name: Attipoe Edmond Kojo
// Student ID: 22444378
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit of 10000: " + ama.deposit(10000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Invalid deposit of 0: " + ama.deposit(0));
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500 with correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
        System.out.println("Transfer 1000 from Ama to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws 2000 (more than balance): " + kofi.withdraw(2000, "5678"));
        // Ama has already used 1500 of the 5000 limit
        System.out.println("Ama withdraws 4000 (breaks daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Ama transfers 4000 (breaks daily limit): " + ama.transfer(kofi, 4000, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("9999", "4321"));
        System.out.println("Change PIN to 12a4: " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN from 1234 to 4321: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw 50 with old PIN: " + ama.withdraw(50, "1234"));
        System.out.println("Withdraw 50 with new PIN: " + ama.withdraw(50, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
            System.out.println("Invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241112222", "12");
            System.out.println("Invalid PIN was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
