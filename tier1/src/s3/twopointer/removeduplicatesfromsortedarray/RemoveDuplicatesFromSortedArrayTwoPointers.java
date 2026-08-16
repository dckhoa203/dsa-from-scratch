package s3.twopointer.removeduplicatesfromsortedarray;

public class RemoveDuplicatesFromSortedArrayTwoPointers {

    // ================================
    // sinal: array đã sorted => two pointer, need:
    // read pointer -> fast pointer
    // write pointer -> slow pointer
    // Time O(n) - Space O(1)

    // ================================
    // fast = explore / read
    // -> what am I currently examining? Hien tai toi dang xem xet cai gi?
    // slow = boundary / write / accepted data
    // -> what does valid processed data end? Du lieu da xu ly hop le ket thuc o dau?

    public static int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int slow = 0;

        for (int fast = 1; fast < nums.length; fast++) {

            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }
        }

        return slow;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3};

        int result = removeDuplicates(nums);

        System.out.println(result);
    }
}
