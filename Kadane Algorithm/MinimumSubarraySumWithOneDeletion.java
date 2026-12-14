public class MinimumSubarraySumWithOneDeletion {

    public static void main(String[] args) {

        int[] arr = {1, -2, 0, 3};
        System.out.println("Output : " + minimumSum(arr));
        
    }


    public static int minimumSum(int[] arr){
        int bestEnding = arr[0];
        int minSum = arr[0];

        for(int i = 0; i < arr.length; i++){
            int value1 = bestEnding + arr[i];
            int value2 = arr[i];

            bestEnding = Math.min(value1, value2);
            minSum = Math.min(minSum, bestEnding);
        }


        return minSum;
    }
    
}
