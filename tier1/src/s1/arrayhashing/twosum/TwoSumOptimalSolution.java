package s1.arrayhashing.twosum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumOptimalSolution {

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++){

            int complement = target - nums[i];

            if (seen.containsKey(complement)){
                return new int[] {
                        seen.get(complement),
                        i
                };
            }

            seen.put(nums[i], i);
        }

        return new int[] {-1, -1};
    }

    public static int[] twoSumWithTrace(int[] nums, int target) {

        Map<Integer, Integer> seen = new HashMap<>();

        System.out.println("Optimal approach: look up each complement in HashMap");

        for (int i = 0; i < nums.length; i++) {

            int current = nums[i];
            int complement = target - current;

            System.out.println(
                    "Index " + i + ": current = " + current
                            + ", need " + complement
                            + ", seen = " + seen
            );

            if (seen.containsKey(complement)) {
                int complementIndex = seen.get(complement);
                System.out.println(
                        "Found " + complement + " at index " + complementIndex
                                + ". Answer = [" + complementIndex + ", " + i + "]"
                );
                return new int[]{complementIndex, i};
            }

            seen.put(current, i);
            System.out.println("Store " + current + " -> " + i);
        }

        System.out.println("No pair found.");
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};

        int target = 9;

        int[] result = twoSumWithTrace(nums, target);

        System.out.println(Arrays.toString(result));
    }
}
