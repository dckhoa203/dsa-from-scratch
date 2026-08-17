package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZerosNaiveApproach {

    // ================================
    // NAIVE 1
    // 1. duyet array
    // 2. copy tat ca so khac 0 sang array moi
    // 3. phan con lai la so 0
    // 4. copy nguoc lai
    // ==================================

    public static void moveZeros(int[] nums) {

        int[] result = new int[nums.length];

        int index = 0;

        for (int num : nums) {
            if (num != 0) {
                result[index++] = num;
            }
        }

        for (int i = 0; i < result.length; i++) {
            nums[i] = result[i];
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};

        moveZeros(nums);

        System.out.println(Arrays.toString(nums));
    }
}
