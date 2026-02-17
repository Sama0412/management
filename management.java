import java.util.Scanner;

public class management {
    int account_number;
    String name;
    double balance;

    management(int acc_no, String n, double bal) {
        account_number = acc_no;
        name = n;
        balance = bal;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount Deposited Successfully");
    }

    void withdrawl(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("amount withdrawl sucessfull");
        } else {
            System.out.println("insufficient amount");
        }
    }

    void checkbalance() {
        System.out.println("your account balance is :" + balance);
    }

    void display() {
        System.out.println("account number is " + account_number);
        System.out.println(" enter your name" + name);
        System.out.println(" your account balance is " + balance);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter account_number");
        int acc_no = sc.nextInt();
        sc.nextLine();

        System.out.println("enter your name");
        String name = sc.nextLine();

        System.out.println("enter your balance");
        double bal = sc.nextDouble();

        management m = new management(acc_no, name, bal);

        int choice;
        double amount;
        do {
            System.out.println("......... banking management system............");
            System.out.println("1.deposit");
            System.out.println("2.withdrawl");
            System.out.println("3,check balance");
            System.out.println("4.account detail");
            System.out.println("5.exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("enter your deposit amount");
                    amount = sc.nextDouble();
                    m.deposit(amount);
                    break;

                case 2:
                    System.out.println("enter your withdrawl amount");
                    amount = sc.nextDouble();
                    m.withdrawl(amount);
                    break;

                case 3:
                    m.checkbalance();
                    break;

                case 4:
                    m.display();
                    break;

                case 5:
                    System.out.println("exit");

                    break;
            }


        } while (choice != 5);
    }
}
