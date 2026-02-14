import java.util.Scanner;

public class LinearSearch {

    public static boolean linear(int[] arr , int key){
        for(int i = 0; i< arr.length ; i++){
            if(arr[i] == key){
                return true;
            }
        }

        return false;
    }

    public static void main(StringFormat[] args) {
        int[] arr = {10,20,30,40,50,60,70,80};
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Key:");
        int key = sc.nextInt();

        if(linear(arr,key)){
            System.out.println("Key found");
        }
        else{
            System.out.println("Key not found");
        }
    }

}
