package s4.slidingwindow.variableslidingwindow;

public class MinSubArrayLenVariableSlidingWindow {

    public static int minSubArrayLen(int[] nums, int target) {
        validateInput(nums, target);

        int left = 0;
        int windowSum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];

            while (windowSum >= target) {
                int currentLength = right - left + 1;
                minLength = Math.min(minLength, currentLength);

                windowSum -= nums[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static int minSubArrayLenWithTrace(int[] nums, int target) {
        validateInput(nums, target);

        int left = 0;
        int windowSum = 0;
        int minLength = Integer.MAX_VALUE;
        System.out.println("Variable window: expand right; shrink left while sum >= " + target + ".");

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];
            System.out.println("Expand right = " + right + " (" + nums[right]
                    + "): window [" + left + ", " + right + "], sum = " + windowSum);

            while (windowSum >= target) {
                int currentLength = right - left + 1;
                minLength = Math.min(minLength, currentLength);
                System.out.println("Target met -> candidate length = " + currentLength
                        + "; remove nums[" + left + "] = " + nums[left]);

                windowSum -= nums[left];
                left++;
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
