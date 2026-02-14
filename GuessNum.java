import java.util.Scanner;

public class GuessNum {

    public static int generateNum(){
        return (int) Math.ceil(Math.random()*100);
    }

    public static void main(String[] args){
        int num = generateNum();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int guessNum = sc.nextInt();
        while(guessNum != num){
            if(guessNum < num){
                System.out.println("Guess Higher");
            }
            else{
                System.out.println("Guess lower");
            }
            System.out.println("Enter number:");
            guessNum = sc.nextInt();
        }

        if(guessNum == num){
            System.out.println("Congrats! you guessed right!");
        }
    }
}
