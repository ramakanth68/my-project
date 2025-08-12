import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        double balance = 0;
        boolean isRunning = true;
        int choice;
        while (isRunning) {
            System.out.println("#####################");
            System.out.println("WELCOME TO HDFC BANK!");
            System.out.println("######################");
            System.out.println("1.Show balance\n2.deposit\n3.Withdraw\n4.Exit\n ############");
            System.out.print("select your choice 1-4 :");
            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> showbalance(balance);
                case 2 -> balance+=deposit();
                case 3 -> balance-=withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("invalid choice");
            }
        }
        //deposit
        //withdraw
        //exit message
    }

    static void showbalance(double balance) {
        System.out.printf("%.2f Rupees\n", balance);
    }
    static double deposit(){
        double amount;
        System.out.println("enter an amount to be deposited:");
        amount=scanner.nextDouble();
        if(amount<0){
            System.out.println("amount cant be negetive");
            return 0;
        }
        else{
            return amount;
        }

    }
    static double withdraw(double balance){
        double amount;
        System.out.println("enter amount to be withdrawn:");
        amount=scanner.nextDouble();
        if(amount>balance){
            System.out.println("in sufficienet funds");
            return 0;
        } else if (amount<0) {
            System.out.println("amount cant be negetive");
            return 0;
        }
        else{
            return amount;
        }
    }
}