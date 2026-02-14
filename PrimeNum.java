import java.util.Scanner;

public class PrimeNum {
    public static void main(StringFormat[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt() ;

        if(num < 2){
            System.out.println("it is not prime number");
            return;
        }

        int count = 0;
        for(int i = 2 ; i < num ;i++){
            if(num % i == 0){
                count++;
            }
        }

        if(count == 0){
            System.out.println("it is prime number");
        }
        else{
            System.out.print( "it is not prime number");
        }
    }
}
