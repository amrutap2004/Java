import java.util.Scanner;

public class TwoDimension {

    public static void main(StringFormat[] args) {
        int[][] arr = {{10,20,30},{40,60,50}};
        Scanner sc = new Scanner(System.in);

        for(int i =0 ; i< arr.length ;i++){
            for(int j =0 ;j < arr[i].length ;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }

}