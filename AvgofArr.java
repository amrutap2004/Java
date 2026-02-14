import java.util.Scanner;

public class AvgofArr {

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i = 0 ; i< arr.length ;i++){
            sum += arr[i];
        }

        System.out.println("Avg of nums: " + sum/5);

    }
}
