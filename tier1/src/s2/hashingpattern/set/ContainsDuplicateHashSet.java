package s2.hashingpattern.set;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicateHashSet {

    public static boolean containsDuplicate(int[] nums) {

        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {

            if (seen.contains(num)) {
                return true;
            }

            seen.add(num);
        }

        return false;
    }

    public static boolean containsDuplicateWithTrace(int[] nums) {

        Set<Integer> seen = new HashSet<>();

        System.out.println("HashSet approach: check whether a value was seen before");

        for (int num : nums) {
            System.out.println("Current = " + num + ", seen = " + seen);

            if (seen.contains(num)) {
                System.out.println("Duplicate found: " + num);
                return true;
            }

            seen.add(num);
            System.out.println("Add " + num);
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
