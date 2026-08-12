package s2.hashingpattern.frequencymap;

public class ValidAnagramNaiveApproach {

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        boolean[] matched = new boolean[t.length()];

        for (char source : s.toCharArray()) {
            boolean found = false;

            for (int j = 0; j < t.length(); j++) {
                if (!matched[j] && source == t.charAt(j)) {
                    matched[j] = true;
                    found = true;
                    break;
                }
            }

            if (!found) {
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

        boolean[] matched = new boolean[t.length()];
        System.out.println("Naive approach: find an unused matching character for each character in s");

        for (char source : s.toCharArray()) {
            boolean found = false;
            System.out.println("Find match for '" + source + "'");

            for (int j = 0; j < t.length(); j++) {
                System.out.println("Check t[" + j + "] = '" + t.charAt(j) + "'");

                if (!matched[j] && source == t.charAt(j)) {
                    matched[j] = true;
                    found = true;
                    System.out.println("Match at index " + j);
                    break;
                }
            }

            if (!found) {
                System.out.println("No unused match for '" + source + "'.");
                return false;
            }
        }

        System.out.println("Every character has a match.");
        return true;
    }


    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        boolean result = isAnagramWithTrace(s, t);

        System.out.println(result);
    }
}
