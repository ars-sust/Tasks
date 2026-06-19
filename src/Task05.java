class Wallet4 {
    private double balance;

    Wallet4(double balance) {
        this.balance = balance;
    }

    void add(double amount) {
        balance += amount;
    }

    double getBalance() {
        return balance;
    }
}

class WalletUtility {

    static void addBonus(Wallet4 wallet, double amount) {
        wallet.add(amount);
    }

    static void swap(Wallet4 w1, Wallet4 w2) {
        Wallet4 temp = w1;
        w1 = w2;
        w2 = temp;
    }
}

public class Task05 {
    public static void main(String[] args) {

        Wallet4 wallet1 = new Wallet4(1000);
        Wallet4 wallet2 = new Wallet4(2000);

        WalletUtility.addBonus(wallet1, 500);

        System.out.println(wallet1.getBalance());

        WalletUtility.swap(wallet1, wallet2);

        System.out.println(wallet1.getBalance());
        System.out.println(wallet2.getBalance());
    }
}