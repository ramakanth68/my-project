import java.util.Scanner;
public class Main {

    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
       String item;
       double price;
       int quantity;
       double total;

       System.out.print("What would you like to buy sir/madam: ");
       item = scanner.nextLine();

        System.out.print("set the price for the item: ");
        price = scanner.nextDouble();

        System.out.print("select quantity: ");
        quantity=scanner.nextInt();
         total=price*quantity;

        System.out.print("your total bill is : " +total+"₹");


    }
}


output:
What would you like to buy sir/madam: chole kulche
set the price for the item: 60.74
select quantity: 3
your total bill is : 182.22₹
Process finished with exit code 0