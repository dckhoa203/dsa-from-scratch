package s2.hashingpattern.frequencymap;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagramFrequencyMap {

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> freq = new HashMap<>();

        for (Character c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (Character c : t.toCharArray()) {

            if (!freq.containsKey(c)) {
                return false;
            }

            freq.put(c, freq.get(c) - 1);

            if (freq.get(c) == 0) {
                freq.remove(c);
            }
        }

        return freq.isEmpty();
    }

    public static boolean isAnagramWithTrace(String s, String t) {

        if (s.length() != t.length()) {
            System.out.println("Different lengths -> not an anagram.");
            return false;
        }

        Map<Character, Integer> freq = new HashMap<>();
        System.out.println("Build frequency map from s");

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            System.out.println("Count '" + c + "' -> " + freq);
        }

        System.out.println("Remove counts using t");

        for (char c : t.toCharArray()) {
            if (!freq.containsKey(c)) {
                System.out.println("'" + c + "' is missing -> not an anagram.");
                return false;
            }

            int remaining = freq.get(c) - 1;

            if (remaining == 0) {
                freq.remove(c);
            } else {
                freq.put(c, remaining);
            }

            System.out.println("Use '" + c + "' -> " + freq);
        }

        boolean isAnagram = freq.isEmpty();
        System.out.println(isAnagram ? "Map is empty: anagram." : "Counts remain: not an anagram.");

        return isAnagram;
    }


    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        boolean result = isAnagramWithTrace(s, t);

        System.out.println(result);
    }
}
