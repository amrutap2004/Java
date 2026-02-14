import java.util.*;

public class PallindromenNum {
    public static void main(StringFormat[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int org = num;
        int rev = 0;

        while(num != 0){
            int r = num% 10 ;
            rev = (rev * 10) + r;
            num /= 10;
        }

        if(rev == org){
            System.out.println("it is pallindrome");
        }
        else{
            System.out.println("it is not pallindrome");
        }
    }
}
