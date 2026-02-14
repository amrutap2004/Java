import java.util.Scanner;

public class TwoDArrSearch {
    public static void main(StringFormat[] args){
        Scanner sc = new Scanner(System.in);
        int[][] NewArr = ArrayUtility.input2DArray();
        System.out.println("Enter key");
        int key = sc.nextInt();

        for(int i = 0 ; i< NewArr.length ; i++){
            for(int j = 0 ; j<NewArr[i].length ;j++){
                if(key == NewArr[i][j]){
                    System.out.println("key Found");
                    return;
                }
            }
        }

        System.out.println("key not Found");

    }
}
