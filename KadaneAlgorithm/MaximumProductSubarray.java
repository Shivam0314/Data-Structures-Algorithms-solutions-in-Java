package KadaneAlgorithm;

public class MaximumProductSubarray {

    public static void main(String[] args) {

        int[] nums = new int[] { 2, 3, -2, 4 };
        System.out.println("Output : " + maxProduct(nums));

    }

    public static int maxProduct(int[] nums) {

        int currentMin = nums[0];
        int currentMax = nums[0];
        int maxProd = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int value1 = currentMin * nums[i];
            int value2 = currentMax * nums[i];
            int value3 = nums[i];

            currentMin = Math.min(value3, Math.min(value1, value2));
            currentMax = Math.max(value3, Math.max(value1, value2));
            maxProd = Math.max(maxProd, Math.max(currentMax, currentMin));
        }

        return maxProd;
    }

}
