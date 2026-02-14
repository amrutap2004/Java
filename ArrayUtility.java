import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ;i< n ;i++){
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    public static int[][] input2DArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Rows:");
        int r = sc.nextInt();
        System.out.println("Enter Number of cols:");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        for(int i = 0 ;i< r ;i++){
            for(int j = 0; j< c; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        return arr;
    }

    public static void displayArr(int[][] arr){
        System.out.println("Enter Number of cols:");
        for(int i = 0 ;i< arr.length ;i++){
            for(int j = 0; j< arr[i].length; j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

    }
}
