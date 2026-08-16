package s3.twopointer.twosum;

import java.util.Arrays;

public class TwoSumNaiveSolution {

    // ===============================
    // nums = [2, 7, 11, 15]
    // target = 9
    // -> Tim 2 phan tu co tong = 9
    // ===============================

    // naive solution: brute force (vet can)
    // problem: try every possible pair (Thu moi cap co the)
    // Time O(n2)
    // Space O(1)
    public static int[] twoSum(int[] nums, int target) {

        for (int i =0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }

    // better approach: HashMap
    // complete = target - current
    // sinal: The array isn't sorted
    // Time O(n) - Space O(n)
    //
    // ? Can you solve it without extra space?
    // sinal: The array is sorted -> two pointer
    // Time O(n) - Space O(1)

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);

        System.out.println(Arrays.toString(result));
    }

}
