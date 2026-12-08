package KadaneAlgorithm;

public class MinimumSumSubarray {

    public static void main(String[] args) {

        int[] nums = new int[] { 3, -4, 2, -3, -1, 7, -5 };

        System.out.println("Output : " + minSubarraySum(nums));

    }

    public static int minSubarraySum(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int value1 = currentSum + nums[i];
            int value2 = nums[i];

            currentSum = Math.min(value1, value2);
            maxSum = Math.min(currentSum, maxSum);
        }

        return maxSum;
    }

}
