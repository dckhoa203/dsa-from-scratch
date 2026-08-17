package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZeroSwapBySlowFastPointer {

    // fast reads every element; slow is the next non-zero position.
    // Time O(n) - Space O(1)
    public static void moveZeros(int[] nums) {
        int slow = 0;

        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                if (slow != fast) {
                    int temp = nums[slow];
                    nums[slow] = nums[fast];
                    nums[fast] = temp;
                }
                slow++;
            }
        }
    }

    public static void moveZerosWithTrace(int[] nums) {
        int slow = 0;
        System.out.println("Swap approach: slow is the next non-zero position.");

        for (int fast = 0; fast < nums.length; fast++) {
            System.out.println("slow = " + slow + ", fast = " + fast + ", value = " + nums[fast]);

            if (nums[fast] != 0) {
                if (slow != fast) {
                    int temp = nums[slow];
                    nums[slow] = nums[fast];
                    nums[fast] = temp;
                    System.out.println("Swap -> " + Arrays.toString(nums));
                } else {
                    System.out.println("Already in the correct position.");
                }
                slow++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZerosWithTrace(nums);
    }
}
