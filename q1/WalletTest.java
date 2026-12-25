
public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Mensah", "0559876543", "5678");

        System.out.println("Valid Deposit: " + wallet1.deposit(4000));

        System.out.println("Invalid Deposit: " + wallet1.deposit(-500));

        System.out.println("Wrong PIN Withdrawal: " + wallet1.withdraw(500, "1111"));

        System.out.println("Successful Withdrawal: " + wallet1.withdraw(1000, "1234"));

        System.out.println("Transfer: " + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("Withdrawal Above Balance: " + wallet2.withdraw(5000, "5678"));

        System.out.println("Withdrawal Above Daily Limit: " + wallet1.withdraw(4000, "1234"));

        System.out.println("Change PIN: " + wallet1.changePin("1234", "4321"));

        try {
            MoMoWallet wallet3 = new MoMoWallet("John Mensah", "123456", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }
        
        System.out.println("\nWallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
