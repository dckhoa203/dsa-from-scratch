package s4.slidingwindow.fixedsizewindow;

public class MaxSumSlidingWindow {

    /*
    windowSum = windowSum
          + incoming element
          - outgoing element
     */

    /*
    Vì sao right - k là phần tử cần loại?
    index:  0  1  2  3
    nums:  [2, 1, 5, 1]
                        ↑
                      right

      => Công thức tổng quát: nums[right - k]

     */

    public static int maxSum(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid Input");
        }

        int windowSum = 0;

        // Build the first window
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        // Slide the window
        for (int right = k; right < nums.length; right++) {
            int incoming = nums[right];
            int outgoing = nums[right - k];

            windowSum = windowSum + incoming - outgoing;

            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    /*
    [2, 1, 5]              sum = 8
        [1, 5, 1]          sum = 8 - 2 + 1 = 7
           [5, 1, 3]       sum = 7 - 1 + 3 = 9
              [1, 3, 2]    sum = 9 - 5 + 2 = 6
     */
    public static void main(String[] args) {
        int[] nums = new int[]{2, 1, 5, 1, 3, 2};
        int k = 3;

        int result = maxSum(nums, k);

        System.out.println(result);
    }
}
