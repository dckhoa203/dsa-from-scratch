package s4.slidingwindow.fixedsizewindow;

public class MaxSumBruteForce {

    /*
    Time:  O((n - k + 1) × k) ≈ O(n × k)
    Trường hợp k gần bằng n: O(n²)
    Space: O(1)
     */
    public static int maxSum(int[] nums, int k) {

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

    /*
    [2, 1, 5] → 8
    [1, 5, 1] → 7
    [5, 1, 3] → 9
    [1, 3, 2] → 6
     */
    public static void main(String[] args) {
        int[] nums = new int[] {2, 1, 5, 1, 3, 2};
        int k = 3;

        int result = maxSum(nums, k);

        System.out.println(result);
    }

}
