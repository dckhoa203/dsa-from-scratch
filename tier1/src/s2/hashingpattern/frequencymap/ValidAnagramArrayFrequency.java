package s2.hashingpattern.frequencymap;

public class ValidAnagramArrayFrequency {

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++) {

            freq[s.charAt(i) - 'a']++;

            freq[t.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static boolean isAnagramWithTrace(String s, String t) {

        if (s.length() != t.length()) {
            System.out.println("Different lengths -> not an anagram.");
            return false;
        }

        int[] freq = new int[26];
        System.out.println("Array-frequency approach for lowercase English letters");

        for (int i = 0; i < s.length(); i++) {
            char fromS = s.charAt(i);
            char fromT = t.charAt(i);
            freq[fromS - 'a']++;
            freq[fromT - 'a']--;
            System.out.println("Index " + i + ": + '" + fromS + "', - '" + fromT + "'");
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                System.out.println("Remaining count for '" + (char) ('a' + i) + "' = " + freq[i]);
                return false;
            }
        }

        System.out.println("All counts are zero: anagram.");
        return true;
    }


    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        boolean result = isAnagramWithTrace(s, t);

        System.out.println(result);
    }
}
