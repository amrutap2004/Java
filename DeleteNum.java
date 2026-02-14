import java.util.Scanner;

public class DeleteNum {
    public static int[] deleteNumfromArr(int[] arr , int deleteNum){
        int occ = OccuranceArr.occNum(arr, deleteNum);

        int newSize = arr.length - occ;
        int[] newArr = new int[newSize];
        int j = 0;

        for(int i = 0 ;i< arr.length ;i++){
            if(arr[i] != deleteNum && j < newArr.length){
                newArr[j] = arr[i];
                j++;
            }
        }

        return newArr;
    }

    public static void displayArr(int[] arr){
        for(int i = 0 ;i<arr.length ;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Number to delete:");
        int deleteNum = sc.nextInt();

        int[] newArr = deleteNumfromArr(arr , deleteNum);
        System.out.println("Display Array:" );
        displayArr(newArr);
    }
}
