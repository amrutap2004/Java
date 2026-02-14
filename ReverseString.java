import java.lang.*;

public class ReverseString {
    public static void main(StringFormat[] args){
        String str = "Amruta";
        System.out.println(str);
        String s = "";

        for(int i = str.length() - 1;i>=0;i--){
            s = s + str.charAt(i);
        }
        System.out.println(s);

    }
}
