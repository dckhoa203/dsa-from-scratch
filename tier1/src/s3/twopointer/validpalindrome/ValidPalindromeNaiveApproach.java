package s3.twopointer.validpalindrome;

import java.util.Arrays;

public class ValidPalindromeNaiveApproach {

    // =====================================
    // s = "racecar"
    // ? doc xuoi va nguoc giong nhau ko
    // naive solution: reverse string - compare original
    // Time O(n) - Space O(n)
    // =======================================

    private static boolean isPalindrome(String s) {

        String reversed = new StringBuilder(s)
                .reverse().toString();

        System.out.println(reversed);

        return s.equals(reversed);
    }

    private static boolean isPalindrome1(String s) {

        char[] arr = new char[s.length()];
        int index = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            arr[index] = s.charAt(i);
            index++;
        }

        char[] charS = s.toCharArray();

        return Arrays.equals(arr, charS);
    }

    public static void main(String[] args) {

        String s = "racecar";

        boolean result = isPalindrome(s);

        System.out.println(result);
    }
}
