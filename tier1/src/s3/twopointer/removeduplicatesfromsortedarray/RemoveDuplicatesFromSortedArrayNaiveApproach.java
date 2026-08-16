package s3.twopointer.removeduplicatesfromsortedarray;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArrayNaiveApproach {

    // ================================
    // input = [1, 1, 2, 2, 3]
    // expected: [1, 2, 3, ...]
    // return: 3

    // ================================
    // Naive mindset
    // create: result = []
    // !exist: add
    // use set O(n) extra space
    // in-place (yều cầu hơn): O(1) extra space

    // ================================
    // sinal: array đã sorted => two pointer, need:
    // read pointer -> fast pointer
    // write pointer -> slow pointer
    // Time O(n) - Space O(1)

    public static int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        return set.size();
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3};

        int result = removeDuplicates(nums);

        System.out.println(result);
    }
}
