public class SumOfDigonals {
    public static int left(int[][] arr){
        int sum = 0 ;
        for(int i = 0 ; i<arr.length ;i++){
            sum += arr[i][i];
        }
        return sum;
    }

    public static int right(int[][] arr){
        int sum = 0 ;
        for(int i = 0 ; i<arr.length ;i++){
            int ind = arr.length - i - 1 ;
            sum += arr[i][ind];
        }
        return sum;
    }

    public static int sumdiagonals(int[][] arr){
        int sum = left(arr) + right(arr);
        if(arr.length % 2 != 0){
            int ind = arr.length / 2 ;
            sum -= arr[ind][ind];
        }
        return sum ;
    }

    public static void main(StringFormat[] args){
        int[][] arr = ArrayUtility.input2DArray();
        int sumofd = sumdiagonals(arr);
        System.out.println("Sum of Diagonals: "+ sumofd);
    }
}
