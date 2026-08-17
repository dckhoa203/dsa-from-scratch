package s3.twopointer.removeduplicatesfromsortedarray;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArrayNaiveApproach {

    // Uses O(n) extra space; writes unique values back to nums.
    // Time O(n) average - Space O(n)
    public static int removeDuplicates(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int write = 0;

        for (int num : nums) {
            if (seen.add(num)) {
                nums[write++] = num;
            }
        }

        return write;
    }

    public static int removeDuplicatesWithTrace(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int write = 0;

        System.out.println("Extra-space approach: remember values in a HashSet.");

        for (int read = 0; read < nums.length; read++) {
            int current = nums[read];
            System.out.println("read = " + read + ", current = " + current + ", seen = " + seen);

            if (seen.add(current)) {
                nums[write] = current;
                System.out.println("New value -> write nums[" + write + "] = " + current);
                write++;
            } else {
                System.out.println("Duplicate -> skip.");
            }
        }

        System.out.println("Unique prefix: " + Arrays.toString(Arrays.copyOf(nums, write)));
        return write;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3};
        int length = removeDuplicatesWithTrace(nums);
        System.out.println("k = " + length);
    }
}
