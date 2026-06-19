class Wallet3 {
    private double balance;
    private String lastWithdrawMode;

    Wallet3(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        withdraw(amount, "ONLINE");
    }

    void withdraw(double amount, String mode) {
        balance -= amount;
        lastWithdrawMode = mode;
    }

    String getLastWithdrawMode() {
        return lastWithdrawMode;
    }

    double getBalance() {
        return balance;
    }
}

public class Task04 {
    public static void main(String[] args) {
        Wallet3 wallet = new Wallet3(2000);

        wallet.withdraw(500);
        wallet.withdraw(300, "ATM");

        System.out.println(wallet.getBalance());
        System.out.println(wallet.getLastWithdrawMode());
    }
}