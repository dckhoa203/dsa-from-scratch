package s3.twopointer.validpalindrome;

public class ValidPalindromeNaiveApproach {

    // LeetCode Valid Palindrome: ignore non-alphanumeric characters and case.
    // Time O(n) - Space O(n)
    public static boolean isPalindrome(String s) {
        String normalized = normalize(s);
        String reversed = new StringBuilder(normalized).reverse().toString();

        return normalized.equals(reversed);
    }

    public static boolean isPalindromeWithTrace(String s) {
        String normalized = normalize(s);
        String reversed = new StringBuilder(normalized).reverse().toString();

        System.out.println("Normalized: " + normalized);
        System.out.println("Reversed:   " + reversed);
        System.out.println(normalized.equals(reversed) ? "Match -> palindrome." : "Different -> not a palindrome.");

        return normalized.equals(reversed);
    }

    private static String normalize(String s) {
        StringBuilder normalized = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                normalized.append(Character.toLowerCase(c));
            }
        }

        return normalized.toString();
    }

    public static void main(String[] args) {
        boolean result = isPalindromeWithTrace("A man, a plan, a canal: Panama");
        System.out.println(result);
    }
}
