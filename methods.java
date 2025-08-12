public class Main{

    public static void main(String[] args){

        String name="john marston";
        int age=38;

        Happybirthday(name,age);
        Happybirthday(name,age);
        Happybirthday(name,age);
        Happybirthday(name,age);


    }

    static void Happybirthday(String name,int age){

        System.out.println("happy birthday to you!");
        System.out.println("happy birthday to you!");
        System.out.printf("happy birthday to you dear %s !\n",name);
        System.out.print("happy birthday to you!");
    }

}