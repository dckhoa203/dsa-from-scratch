package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZeroCollectNonZeroThenFillZero {

    // ==================================
    // thay vi tao array moi
    // ta overwrite truc tiep
    // Time O(n) - Space O(1)
    // ==================================

    private static void moveZeros(int[] nums) {

        int index = 0;

        for (int num : nums) {
            if (num != 0) {
                nums[index++] = num;
            }
        }

        while (index < nums.length) {
            nums[index++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[]{0, 1, 0, 3, 12};

        moveZeros(nums);

        System.out.println(Arrays.toString(nums));
    }
}
