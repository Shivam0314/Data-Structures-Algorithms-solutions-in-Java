package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {

        String s = "abcabcbb";
        System.out.println("Output : " + lengthOfLongestSubstring(s));

    }

    public static int lengthOfLongestSubstring(String s) {

        int low = 0;
        int high = 0;
        int maxLen = -1;

        Map<Character, Integer> sMap = new HashMap<>();

        while (high < s.length()) {
            char ch = s.charAt(high);
            sMap.put(ch, sMap.getOrDefault(ch, 0) + 1);

            while (sMap.get(ch) > 1) {
                char leftCh = s.charAt(low);
                sMap.put(leftCh, sMap.get(leftCh) - 1);

                if (sMap.get(leftCh) == 0) {
                    sMap.remove(leftCh);
                }
                low++;
            }
            maxLen = Math.max(maxLen, high - low + 1);
            high++;
        }

        return maxLen;

    }

}
