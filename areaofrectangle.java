import java.util.Scanner;
public class Main {

    public static void main(String[] args){

       double length=0;
       double width=0;
       double area=0;

       Scanner scanner = new Scanner(System.in);
        System.out.println("enter the length of the rectangle: ");
        length = scanner.nextDouble();

        System.out.println("enter the width of the rectangle: ");
        width = scanner.nextDouble();

        area = length*width;
        System.out.println("the are of the rectangle is :"+ area+"cm^2");
        scanner.close();
    }
}


