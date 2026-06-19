class Wallet2 {
    private double balance;
    private final int id;
    private static int counter = 1;

    Wallet2() {
        this(0);
    }

    Wallet2(double balance) {
        this.balance = balance;
        this.id = counter++;
    }

    int getId() {
        return this.id;
    }

    double getBalance() {
        return this.balance;
    }
}

public class Task03 {
    public static void main(String[] args) {
        Wallet2 w1 = new Wallet2();
        Wallet2 w2 = new Wallet2(1000);

        System.out.println(w1.getId());
        System.out.println(w2.getId());
    }
}