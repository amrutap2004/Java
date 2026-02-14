import java.util.*;

public class SwapNumbers {
    public static void main(StringFormat args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Number:");
        int a = sc.nextInt();
        System.out.println("Enter Number:");
        int b = sc.nextInt();

        int c = a;
        a = b;
        b = c;
        System.out.println("a: " + a);
        System.out.println("b: " + b);
    }
}
