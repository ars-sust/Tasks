class Wallet {
    private double balance;

    Wallet(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        this.balance += amount;
    }

    void withdraw(double amount) {
        this.balance -= amount;
    }

    double getBalance() {
        return this.balance;
    }
}

public class Task02 {
    public static void main(String[] args) {
        Wallet wallet = new Wallet(1000);

        wallet.deposit(500);
        wallet.withdraw(200);

        System.out.println(wallet.getBalance());
    }
}