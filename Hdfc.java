import java.util.Scanner;

class Account {
    String userName;
    Long accountNo;
    double balance = 1000;
    static String IFSC = "HDFC002451";
    long phno;
    private int pin;

    Account(String userName, long phno, int pin) {
        this.userName = userName;
        this.phno = phno;
        this.pin = pin;
        this.accountNo = generateAccno();
    }

    double getBalance() {
        return balance;
    }

    long generateAccno() {
        long no = (long) (Math.random() * 9000000) + 1000000;
        return no;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("deposit is successfully");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("withdraw successfully");
        } else {
            System.out.println("insufficient balance");
        }
    }

    void changepin(int pinn) {
        pin = pinn;
        System.out.println("the pin changed successfully");
    }
}

public class Hdfc {

    static Scanner sc = new Scanner(System.in);

    public static void main(String args[]) {

        System.out.println("1.create account");

        Account a1 = null;
        double amount;
        int pinn;
        int option;

        do {
            option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.println("enter your name :");
                    String userName = sc.next();

                    System.out.println("enter your ph no:");
                    long phno = sc.nextLong();

                    System.out.println("enter the pin:");
                    int pin = sc.nextInt();

                    a1 = new Account(userName, phno, pin);
                    System.out.println("created successfully");
                    break;

                case 2:
                    System.out.println("the balance is " + a1.getBalance());
                    break;

                case 0:
                    System.out.println("thank u");
                    break;

                case 3:
                    System.out.println("enter the amount to deposite");
                    amount = sc.nextDouble();
                    a1.deposit(amount);
                    break;

                case 4:
                    System.out.println("enter the amout to withdraw :");
                    amount = sc.nextDouble();
                    a1.withdraw(amount);
                    break;

                case 5:
                    System.out.println("enter the new pin");
                    pinn = sc.nextInt();
                    a1.changepin(pinn);
                    break;
            }

        } while (option != 0);
    }
}