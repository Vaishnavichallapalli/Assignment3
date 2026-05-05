package Bank;
import java.util.Scanner;
public class BankAccountManagement {
    double balance;
    BankAccountManagement(double balance) {
        this.balance = balance;
    }
    void deposit(double amt) {
        if (amt > 0 && amt <= 50000) {
            balance += amt;
            System.out.println("Deposit successful");
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Deposit limit exceeded");
        }
    }
    void withdraw(double amt) {
        if (amt > 0 && balance - amt >= 1000) {
            balance -= amt;
            System.out.println("Withdrawal successful");
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Minimum balance required (₹1000)");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter initial balance: ");
        double initialBalance = sc.nextDouble();
        BankAccountManagement account =
                new BankAccountManagement(initialBalance);

        System.out.print("Enter deposit amount: ");
        account.deposit(sc.nextDouble());

        System.out.print("Enter withdrawal amount: ");
        account.withdraw(sc.nextDouble());

        sc.close();
    }
}
