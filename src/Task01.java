public class Task01 {

    static double deposit(double balance, double amount) {
        return balance + amount;
    }

    static double withdraw(double balance, double amount) {
        return balance - amount;
    }

    public static void main(String[] args) {
        double balance_1 = 1000;
        double balance_2 = 500;

        balance_1 = deposit(balance_1, 200);
        balance_2 = withdraw(balance_2, 100);

        System.out.println(balance_1);
        System.out.println(balance_2);
    }
}