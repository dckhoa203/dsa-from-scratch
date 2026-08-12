package s2.hashingpattern.frequencymap;

import java.util.Arrays;

public class ValidAnagramSortSolution {
    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        char[] sortedS = s.toCharArray();
        char[] sortedT = t.toCharArray();
        Arrays.sort(sortedS);
        Arrays.sort(sortedT);

        return Arrays.equals(sortedS, sortedT);
    }

    public static boolean isAnagramWithTrace(String s, String t) {

        if (s.length() != t.length()) {
            System.out.println("Different lengths -> not an anagram.");
            return false;
        }

        char[] sortedS = s.toCharArray();
        char[] sortedT = t.toCharArray();
        Arrays.sort(sortedS);
        Arrays.sort(sortedT);

        System.out.println("Sorted s = " + Arrays.toString(sortedS));
        System.out.println("Sorted t = " + Arrays.toString(sortedT));

        boolean isAnagram = Arrays.equals(sortedS, sortedT);
        System.out.println(isAnagram ? "Arrays match." : "Arrays do not match.");

        return isAnagram;
    }


    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        boolean result = isAnagramWithTrace(s, t);

        System.out.println(result);
    }
}
