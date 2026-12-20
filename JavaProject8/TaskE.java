import java.util.Scanner;

class BankAccount {
    int accountNumber;
    int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

public class TaskE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(sc.nextInt());

        while (sc.hasNext()) {
            String operation = sc.next();
            int amount = sc.nextInt();

            if (operation.equals("deposit")) {
                account.deposit(amount);
            } else if (operation.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}