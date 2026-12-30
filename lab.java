import java.util.Scanner;
public class lab{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the restuarant name");
        String name=input.next();
        System.out.println("Enter the amt:");
        float amt=input.nextFloat();
        System.out.println("Enter the tip percentage:");
        int tip=input.nextInt();
        System.out.println("Enter the no. of people:");
        int friends=input.nextInt();
        System.out.println("The receipt");
        System.out.println("The "+name);
        System.out.println("The bill amt is:"+amt);
        System.out.println("The tip percentage is:"+tip);
        float bill=amt+(amt*tip/100);
        System.out.println("The total bill is:"+bill);
        float split=bill/friends;
        System.out.println("The split amt is :"+split);
        input.close();
    }
    
}
