package FastAndSlowPointers;

public class HappyNumber {

    public static void main(String[] args) {

        int num = 19;
        System.out.println("Output : " + isHappy(num));

        int num2 = 2;
        System.out.println("Output : " + isHappy(num2));

    }

    public static boolean isHappy(int n) {

        int slow = n;
        int fast = n;

        while (fast != 1) {
            slow = sumOfSquaresOfDigits(slow);
            fast = sumOfSquaresOfDigits(sumOfSquaresOfDigits(fast));

            if (slow == fast && slow != 1) {
                return false;
            }
        }
        return true;
    }

    public static int sumOfSquaresOfDigits(int nums) {

        int sum = 0;
        while (nums > 0) {
            int rem = nums % 10;
            sum += rem * rem;
            nums = nums / 10;
        }
        return sum;

    }

}
