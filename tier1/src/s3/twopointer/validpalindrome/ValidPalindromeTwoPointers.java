package s3.twopointer.validpalindrome;

public class ValidPalindromeTwoPointers {

    // Ignore non-alphanumeric characters and compare case-insensitively.
    // Time O(n) - Space O(1)
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static boolean isPalindromeWithTrace(String s) {
        int left = 0;
        int right = s.length() - 1;

        System.out.println("Two Pointers: skip non-alphanumeric characters.");

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                System.out.println("Skip left '" + s.charAt(left) + "'");
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                System.out.println("Skip right '" + s.charAt(right) + "'");
                right--;
            }

            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));
            System.out.println("Compare '" + leftChar + "' and '" + rightChar + "'");

            if (leftChar != rightChar) {
                System.out.println("Different -> not a palindrome.");
                return false;
            }

            left++;
            right--;
        }

        System.out.println("All symmetric characters match.");
        return true;
    }

    public static void main(String[] args) {
        boolean result = isPalindromeWithTrace("A man, a plan, a canal: Panama");
        System.out.println(result);
    }
}
