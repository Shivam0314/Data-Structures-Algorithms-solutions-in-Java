package KadaneAlgorithm;

public class MaximumSubarray {

    public static void main(String[] args) {

        int[] nums = new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        System.out.println("Output : " + maxSubArray(nums));

    }

    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int minSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int value1 = currentSum + nums[i];
            int value2 = nums[i];

            currentSum = Math.max(value1, value2);
            minSum = Math.max(currentSum, minSum);
        }

        return minSum;
    }

}
