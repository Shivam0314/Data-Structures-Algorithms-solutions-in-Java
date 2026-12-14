
public class MaximumSubarraySumWithOneDeletion {

    public static void main(String[] args) {

        int[] arr = { 1, -2, 0, 3 };
        System.out.println("Output : " + maximumSum(arr));

        int[] arr2 = { -2, 1, -3, 4, -1, 2 };
        System.out.println("Output : " + maximumSum2(arr2));

    }

    public static int maximumSum(int[] arr) {

        int bestEnding = arr[0];
        int maxSum = 0;

        for (int i = 0; i < arr.length; i++) {
            int value1 = bestEnding + arr[i];
            int value2 = arr[0];
            bestEnding = Math.max(value1, value2);
            maxSum = Math.max(maxSum, bestEnding);
        }
        return maxSum;
    }

    public static int maximumSum2(int[] arr) {

        // Sum with no skip ==> noDelete
        // Sum with oneskip ==> oneDelete

        int noDelete = arr[0];
        int oneDelete = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            oneDelete = Math.max(oneDelete + arr[i], noDelete);

            noDelete = Math.max(noDelete + arr[i], arr[i]);

            maxSum = Math.max(maxSum, Math.max(oneDelete, noDelete));

        }

        return maxSum;

    }

}
