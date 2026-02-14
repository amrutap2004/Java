import java.util.Scanner;

public class OccuranceArr {

    public static int occNum(int[] arr , int key){
        int count = 0;

        for(int i = 0 ;i< arr.length ;i++){
            if(arr[i] == key){
                count++;
            }
        }

        return count;
    }

    public static void main(StringFormat[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0 ; i< arr.length ;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Key:");
        int key = sc.nextInt();


        System.out.println("Occurance in array of key:" + occNum(arr , key));
    }
}
