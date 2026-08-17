package s3.twopointer.removeduplicatesfromsortedarray;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArrayTwoPointers {

    // nums must be sorted.
    // Invariant: nums[0..slow] contains all unique values processed so far.
    // fast reads; slow marks the final accepted value.
    // Time O(n) - Space O(1)
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int slow = 0;

        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                nums[++slow] = nums[fast];
            }
        }

        return slow + 1;
    }

    public static int removeDuplicatesWithTrace(int[] nums) {
        if (nums.length == 0) {
            System.out.println("Empty array -> k = 0");
            return 0;
        }

        int slow = 0;
        System.out.println("Invariant: nums[0..slow] is the unique prefix.");

        for (int fast = 1; fast < nums.length; fast++) {
            System.out.println("slow = " + slow + " (" + nums[slow] + "), fast = "
                    + fast + " (" + nums[fast] + ")");

            if (nums[fast] != nums[slow]) {
                nums[++slow] = nums[fast];
                System.out.println("New value -> write at " + slow + ", prefix = "
                        + Arrays.toString(Arrays.copyOf(nums, slow + 1)));
            } else {
                System.out.println("Duplicate -> keep slow where it is.");
            }
        }

        int length = slow + 1;
        System.out.println("k = " + length + ", unique prefix = "
                + Arrays.toString(Arrays.copyOf(nums, length)));
        return length;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3};
        int length = removeDuplicatesWithTrace(nums);
        System.out.println("k = " + length);
    }
}
