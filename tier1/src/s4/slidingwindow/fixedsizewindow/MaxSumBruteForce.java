package s4.slidingwindow.fixedsizewindow;

public class MaxSumBruteForce {

    /*
    Time:  O((n - k + 1) × k) ≈ O(n × k)
    Trường hợp k gần bằng n: O(n²)
    Space: O(1)
     */
    public static int maxSum(int[] nums, int k) {
        validateInput(nums, k);

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= nums.length - k; i++) {

            int currentSum = 0;

            for (int j = i; j < i + k; j++) {
                currentSum += nums[j];
            }

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static int maxSumWithTrace(int[] nums, int k) {
        validateInput(nums, k);

        int maxSum = Integer.MIN_VALUE;
        System.out.println("Brute force: calculate every window of size " + k + ".");

        for (int left = 0; left <= nums.length - k; left++) {
            int currentSum = 0;

            for (int right = left; right < left + k; right++) {
                currentSum += nums[right];
            }

            System.out.println("Window [" + left + ", " + (left + k - 1)
                    + "] has sum = " + currentSum);
            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Maximum sum = " + maxSum);
        return maxSum;
    }

    private static void validateInput(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("nums must be non-empty and k must be in [1, nums.length]");
        }
    }

    /*
    [2, 1, 5] → 8
    [1, 5, 1] → 7
    [5, 1, 3] → 9
    [1, 3, 2] → 6
     */
    public static void main(String[] args) {
        int[] nums = new int[] {2, 1, 5, 1, 3, 2};
        int k = 3;

        int result = maxSumWithTrace(nums, k);

        System.out.println(result);
    }

}
