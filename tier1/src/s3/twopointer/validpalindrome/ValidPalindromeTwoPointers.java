package s3.twopointer.validpalindrome;

public class ValidPalindromeTwoPointers {

    // =====================================
    // s = "racecar"
    // ? doc xuoi va nguoc giong nhau ko
    // Time O(n) - Space O(1)
    // =======================================
    // approach evolution:
    // =======================================
    // Reverse + compare
    // O(n) time / O(n) space
    //     ↓
    // Notice symmetric positions
    //    ↓
    // Two pointers
    //    ↓
    // O(n) time / O(1) space
    // =======================================

    public static boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "racecar";

        boolean result = isPalindrome(s);

        System.out.println(result);
    }

}
