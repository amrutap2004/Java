public class DiceRoll {

    int roll(){
        double num = Math.random() * 6;
        return (int)(Math.ceil(num));
    }

    public static void main(String[] args){
        DiceRoll dice = new DiceRoll();
        for(int i = 0 ; i<5 ;i++){
            System.out.println(dice.roll());
        }
    }
}
