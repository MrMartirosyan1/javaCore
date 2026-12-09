package lesson6;


public class AccountDemo {
    static class Account {
        int balance;

        Account(int balance) {
            this.balance = balance;
        }

        boolean hasMoreThan(Account other) {
            return this.balance > other.balance;
        }
    }

    static void addBonus(Account acc) {
        acc.balance += 100;
    }

    public static void main(String[] args) {
        Account x = new Account(500);
        Account y = new Account(300);

        System.out.println(x.hasMoreThan(y));
        addBonus(y);
        System.out.println(y.balance);
    }
}
