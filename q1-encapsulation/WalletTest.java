// Name: Wumbei Ayman Saani Wumbei
// Student ID: 22467023
// Question: 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Asare", "0559876543", "5678");

        System.out.println("VALID DEPOSIT: " + wallet1.deposit(6000));
        System.out.println("INVALID DEPOSIT: " + wallet1.deposit(-100));

        System.out.println("WRONG PIN WITHDRAWAL: " + wallet1.withdraw(500, "0000"));
        System.out.println("SUCCESSFUL WITHDRAWAL: " + wallet1.withdraw(1000, "1234"));

        System.out.println("SUCCESSFUL TRANSFER: " + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("WITHDRAWAL ABOVE BALANCE: " + wallet1.withdraw(10000, "1234"));
        System.out.println("WITHDRAWAL ABOVE DAILY LIMIT: " + wallet1.withdraw(4000, "1234"));

        System.out.println("CHANGE PIN: " + wallet1.changePin("1234", "4321"));

        try {
            MoMoWallet wallet3 = new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("INVALID PHONE CAUGHT: " + e.getMessage());
        }

        System.out.println();

        System.out.println("FINAL WALLETS:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Wallet 1 Transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 Transactions: " + wallet2.getTransactionCount());
    }
}
