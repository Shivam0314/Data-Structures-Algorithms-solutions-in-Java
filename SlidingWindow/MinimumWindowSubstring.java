package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        System.out.println("Output : " + minWindow(s, t));

    }

    public static String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> tMap = new HashMap<>();

        for (int high = 0; high < t.length(); high++) {
            char rightChar = t.charAt(high);
            tMap.put(rightChar, tMap.getOrDefault(rightChar, 0) + 1);

        }

        Map<Character, Integer> sMap = new HashMap<>();

        int low = 0;
        int high = 0;
        int minLen = Integer.MAX_VALUE;
        int have = 0;
        int need = tMap.size();
        int startIdx = 0;

        while (high < s.length()) {
            char rightChar = s.charAt(high);
            sMap.put(rightChar, sMap.getOrDefault(rightChar, 0) + 1);

            if (tMap.containsKey(rightChar) && sMap.get(rightChar).intValue() == tMap.get(rightChar).intValue()) {
                have++;
            }

            while (have == need) {
                int windowLen = high - low + 1;

                if (windowLen < minLen) {
                    minLen = windowLen;
                    startIdx = low;
                }
                char leftChar = s.charAt(low);
                sMap.put(leftChar, sMap.get(leftChar) - 1);

                if (tMap.containsKey(leftChar) && sMap.get(leftChar).intValue() < tMap.get(leftChar).intValue()) {
                    have--;
                }
                low++;
            }
            high++;
        }

        if (minLen == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(startIdx, startIdx + minLen);
    }
}
