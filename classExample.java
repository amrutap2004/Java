import java.util.Scanner;

public class classExample {

    public static class Circle{
        final double pi = 3.142;
        int r;

        public Circle(int r){
            this.r = r;
        }

        public double area(int r){
            return pi* Math.pow(r , 2);
        }

        public double circumferance(int r){
            return 2* pi* r;
        }

        @Override
        public String toString() {
            return "Area of circle: " + area(r) + " circumferance: " + circumferance(r);
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Radius:");
        int r = sc.nextInt();
        Circle c = new Circle(r);
        System.out.println(c);
    }

}
