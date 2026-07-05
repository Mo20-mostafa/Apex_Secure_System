
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Account Holder Name: ");
        String account_holder_name = scanner.next();

        System.out.println("Enter Initial Balance:");
        double balancee = Account.getValidAmount(scanner);


        System.out.println("Account Type (Savings/Checking): ");
        String accountType = scanner.next();


        Account myAccount = new Account(account_holder_name, balancee, accountType);


        System.out.println("\n--- Account Created ---");

        while (true){
            System.out.println("\n******* choose the operations***********\n");
            System.out.println("\n1-show account name ");
            System.out.println("\n2-show my balance ");
            System.out.println("\n3-Deposit ");
            System.out.println("\n4-Withdraw ");
            System.out.println("\n5-Exit");
            int number  = scanner.nextInt();
            switch (number){
                case 1:
                    System.out.println(myAccount.accountHolder);break;
                case 2:
                    System.out.println(myAccount.balance);break;
                case 3:
                    System.out.println("Deposit: ");
                    double amount =scanner.nextDouble();
                    myAccount.deposit(amount);
                    break;
                case 4:
                    System.out.println("Withdraw: ");
                    double need = scanner.nextDouble();
                    myAccount.withdraw(need);
                    break;
                case 5:
                    System.out.println("Thank you for banking with us \n\n  ****Enjoy your day****\n");
                    System.exit(0);
                default:
            }

        }









    }

    static class Account {
        String accountHolder;
        double balance;
        String accountType;

        Account(String accountHolder, double balance, String accountType) {
            this.accountHolder = accountHolder;
            this.balance = balance;
            this.accountType = accountType;

        }



        public static double getValidAmount(Scanner scanner) {
            while (!scanner.hasNextDouble()) {
                System.out.println("Error: That is not a valid number.");
                System.out.println("Please enter a numeric amount:");
                scanner.next();
            }
            double input = scanner.nextDouble();
            if(input<0){
                    System.out.println("Warning: Starting with a negative balance.");
            }
            return input;
        }



        void  deposit(double amount){
            if(amount > 0) {
                balance += amount;
                System.out.println("New balance: $" + balance);
            }
            else{
                System.out.println("Error:Please enter a positive number: ");
            }
        }


        void withdraw(double withdraw){
            if(withdraw > balance) {
                System.out.println("DECLINED: Insufficient funds.");
            }
            else if(withdraw <=0 ){
                System.out.println("Invalid amount.");
            }
            else{
                balance -= withdraw ;
                System.out.println("Withdrawn. Total: $"+balance);
            }
        }


    }
}