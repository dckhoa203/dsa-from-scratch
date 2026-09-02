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
        validateInput(nums, k);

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

    public static int maxSumWithTrace(int[] nums, int k) {
        validateInput(nums, k);

        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;
        System.out.println("Build first window [0, " + (k - 1) + "]: sum = " + windowSum);

        for (int right = k; right < nums.length; right++) {
            int incoming = nums[right];
            int outgoing = nums[right - k];
            windowSum = windowSum + incoming - outgoing;

            System.out.println("Slide to window [" + (right - k + 1) + ", " + right + "]: +"
                    + incoming + ", -" + outgoing + ", sum = " + windowSum);
            maxSum = Math.max(maxSum, windowSum);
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
    [2, 1, 5]              sum = 8
        [1, 5, 1]          sum = 8 - 2 + 1 = 7
           [5, 1, 3]       sum = 7 - 1 + 3 = 9
              [1, 3, 2]    sum = 9 - 5 + 2 = 6
     */
    public static void main(String[] args) {
        int[] nums = new int[]{2, 1, 5, 1, 3, 2};
        int k = 3;

        int result = maxSumWithTrace(nums, k);

        System.out.println(result);
    }
}
