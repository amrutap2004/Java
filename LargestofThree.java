public class LargestofThree {
    public static void main(StringFormat[] args){
        int a = 15 , b= 45 , c = 30;

        if(a >= b && a >= c){
            System.out.println(a + " is largest");
        }
        else if(b >= a && b >= c){
            System.out.println(b + " is largest");
        }
        else{
            System.out.println(c + " is largest");
        }
    }
}
