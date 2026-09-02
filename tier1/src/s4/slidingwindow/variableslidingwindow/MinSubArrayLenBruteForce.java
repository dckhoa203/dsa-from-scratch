package s4.slidingwindow.variableslidingwindow;

public class MinSubArrayLenBruteForce {

    public static int minSubArrayLen(int[] nums, int target) {
        validateInput(nums, target);

        int minLength = Integer.MAX_VALUE;

        for (int left = 0; left< nums.length; left++) {
            int sum = 0;

            for (int right = left; right < nums.length; right++) {
                sum += nums[right];

                if (sum >= target) {
                    int currentLength = right - left + 1;
                    minLength = Math.min(currentLength, minLength);
                    break;
                }
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static int minSubArrayLenWithTrace(int[] nums, int target) {
        validateInput(nums, target);

        int minLength = Integer.MAX_VALUE;
        System.out.println("Brute force: expand every subarray until its sum reaches " + target + ".");

        for (int left = 0; left < nums.length; left++) {
            int sum = 0;

            for (int right = left; right < nums.length; right++) {
                sum += nums[right];
                System.out.println("Window [" + left + ", " + right + "]: sum = " + sum);

                if (sum >= target) {
                    int currentLength = right - left + 1;
                    minLength = Math.min(currentLength, minLength);
                    System.out.println("Reached target -> candidate length = " + currentLength);
                    break;
                }
            }
        }

        int result = minLength == Integer.MAX_VALUE ? 0 : minLength;
        System.out.println("Minimum length = " + result);
        return result;
    }

    private static void validateInput(int[] nums, int target) {
        if (nums == null || target <= 0) {
            throw new IllegalArgumentException("nums must not be null and target must be positive");
        }

        for (int num : nums) {
            if (num <= 0) {
                throw new IllegalArgumentException("nums must contain only positive integers");
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 1, 2, 4, 3};
        int target = 7;

        int result = minSubArrayLenWithTrace(nums, target);

        System.out.println(result);
    }
}
