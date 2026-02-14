import java.util.Scanner;

public class MinMax {

    public static int minVal(int[] arr ){
        if(arr.length == 0){
            return Integer.MAX_VALUE;
        }
        int min = arr[0];
        for(int i = 1 ; i<arr.length ;i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        return min;

    }

    public static int maxVal(int[] arr ){
        if(arr.length == 0){
            return Integer.MIN_VALUE;
        }

        int max = arr[0];
        for(int i = 1 ; i<arr.length ;i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Min val : " + minVal(arr));
        System.out.println("Max val : " + maxVal(arr));

    }
}
