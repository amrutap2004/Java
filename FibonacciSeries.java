import java.util.*;

public class FibonacciSeries {
    public static void main(StringFormat[] args){
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 1;
        int n = sc.nextInt() ;
        System.out.print(num1 + " " + num2 + " ");
        while((n -2)> 0){
           int num3 = num1 + num2;
           System.out.print(num3 + " ");
           num1 = num2;
           num2 = num3;
           n--;
        }
    }
}
