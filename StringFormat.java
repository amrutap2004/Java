public class StringFormat {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("First ");
        sb.append("Second ");
        sb.append(40);
        sb.append(10.45);

        System.out.println(sb);

        String firstN = "Amruta";
        String lastN = "Patil";
        String rollno = "145";

        System.out.println(firstN.concat(lastN).concat(rollno));
    }
}
