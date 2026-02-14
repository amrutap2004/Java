import java.util.Scanner;

public class MergeTwoSortedArr {

    public static void merge(int[] arr , int[] arr2){
        int i =0 , j =0 , k=0;
        int newSize = arr.length + arr2.length;
        int[] newArr = new int[newSize];

        while(i <arr.length && j < arr2.length){
            if(arr[i] < arr2[j]){
                newArr[k] = arr[i];
                i++;
                k++;
            }
            else {
                newArr[k] = arr2[j];
                k++;
                j++;
            }
        }

        while(i < arr.length){
            newArr[k] = arr[i];
            i++;
            k++;
        }

        while(j < arr2.length){
            newArr[k] = arr2[j];
            j++;
            k++;
        }

        DeleteNum.displayArr(newArr);
    }

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        int[] arr2 = new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first arr:");
        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter second arr:");
        for(int i = 0 ; i< arr2.length ;i++){
            arr2[i] = sc.nextInt();
        }

        merge(arr , arr2);
    }
}
