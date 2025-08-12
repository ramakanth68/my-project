import java.util.Random;
import java.util.Scanner;
public class Main {

    public static void main(String[] args){
        Random random=new Random();
        int number1;
        int number2;
        int number3;

        number1= random.nextInt(1,7);
        number2= random.nextInt(33,77);
        number3= random.nextInt(11,1000);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);





    }
}


