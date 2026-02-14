import java.util.Scanner;

public class RevArr {
    public static void reverseArr(int[] arr){
        int i =0 ;
        while(i < (arr.length /2) ){
            int temp = arr[i];
            arr[i] = arr[(arr.length - 1) - i];
            arr[(arr.length - 1) - i] = temp;
            i++;
        }
    }

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        reverseArr(arr);
        System.out.println("Reverse Array:");
        DeleteNum.displayArr(arr);
    }

}
