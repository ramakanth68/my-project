public class bank {
    static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args){

        double balance=0;
        Boolean isRunning=true;
        int choice=0;

        while(isRunning){
            System.out.println("===============");
            System.out.println("Welcome to AXIX bank");
            System.out.println("====================");
            System.out.println("choose your choice:");
            System.out.println("1.show balance 2.deposit 3.withdraw 4.exit");
            choice=scanner.nextInt();
            switch(choice){
                case 1->showBalance(balance);
                case 2->balance=balance+deposit(balance);
                case 3->balance=balance-withdraw(balance);
                case 4->isRunning=false;

            }
        }
    }
    static void showBalance(double balance){
        System.out.println("your current balance is: "+balance);

    }
    static double deposit(double balance){
        System.out.println("enter the amount to be deposited:");
        double amount=scanner.nextInt();
        if(amount<0){
            System.out.println("amount cant be negetive");
            return 0;
        }
        else {
            return amount;
        }
    }
    static double withdraw(double balance){
        System.out.println("enter the amount to be withdraw:");
        double amount=scanner.nextInt();
        if(amount>balance){
            System.out.println("insufficient funds");
            return 0;
        } else if (amount<0) {
            System.out.println("amount cant be negetive");
            return 0;
        }else {
            return amount;
        }
    }

}