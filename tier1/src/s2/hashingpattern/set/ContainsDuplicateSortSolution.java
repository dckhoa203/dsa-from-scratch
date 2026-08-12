package s2.hashingpattern.set;

import java.util.Arrays;

public class ContainsDuplicateSortSolution {

    public static boolean containsDuplicate(int[] nums) {

        Arrays.sort(nums);

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }

        return false;
    }

    public static boolean containsDuplicateWithTrace(int[] nums) {

        System.out.println("Sort approach: sort, then compare adjacent values");
        Arrays.sort(nums);
        System.out.println("Sorted nums: " + Arrays.toString(nums));

        for (int i = 1; i < nums.length; i++) {
            System.out.println("Check " + nums[i - 1] + " and " + nums[i]);

            if (nums[i] == nums[i - 1]) {
                System.out.println("Duplicate found: " + nums[i]);
                return true;
            }
        }

        System.out.println("No duplicate found.");
        return false;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 1};

        boolean result = containsDuplicateWithTrace(nums);

        System.out.println(result);
    }
}
