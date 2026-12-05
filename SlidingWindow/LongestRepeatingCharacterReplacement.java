package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class LongestRepeatingCharacterReplacement {

    public static void main(String[] args) {
        String s = "ABAB";
        int k = 2;

        System.out.println("Output : " + characterReplacement(s, k));

        String s1 = "AABABBA";
        int k1 = 1;

        System.out.println("Output : " + characterReplacement(s1, k1));

    }

    public static int characterReplacement(String s, int k) {

        int low = 0;
        int high = 0;
        int maxLen = 0;
        int maxFreq = 0;
        int windowLen = 0;

        int[] sFreq = new int[256];

        while (high < s.length()) {
            char rightChar = s.charAt(high);
            sFreq[rightChar]++;

            maxFreq = Math.max(maxFreq, sFreq[rightChar]);

            windowLen = high - low + 1;

            if (windowLen - maxFreq > k) {
                char leftChar = s.charAt(low);
                sFreq[leftChar]--;
                low++;
            }

            windowLen = high - low + 1;
            maxLen = Math.max(maxLen, windowLen); // OR maxLen = Math.max(maxLen, high - low + 1);
            high++;
        }

        return maxLen;

    }
}
