package s2.hashingpattern.set;

public class ContainsDuplicateNaiveApproach {

    public static boolean containsDuplicate(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] == nums[j]) {
                    return true;
                }
            }

        }

        return false;
    }

    public static boolean containsDuplicateWithTrace(int[] nums) {

        System.out.println("Naive approach: compare every pair");

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                System.out.println("Check " + nums[i] + " and " + nums[j]);

                if (nums[i] == nums[j]) {
                    System.out.println("Duplicate found: " + nums[i]);
                    return true;
                }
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
