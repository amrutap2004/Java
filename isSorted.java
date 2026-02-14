import java.util.Scanner;

public class isSorted {

    public static boolean assendingOrd(int[] arr){
        if(arr.length == 0 ){
            return true;
        }

        for(int i = 0 ;i < arr.length - 1 ; i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }

        return true;

    }

    public static boolean decendingOrd(int[] arr){
        if(arr.length == 0 ){
            return true;
        }

        for(int i = 0 ;i < arr.length - 1 ; i++){
            if(arr[i] < arr[i+1]){
                return false;
            }
        }

        return true;
    }

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Is sorted:" + (assendingOrd(arr) || decendingOrd(arr)));

    }
}
