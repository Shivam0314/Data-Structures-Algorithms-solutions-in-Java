package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithKDistinctCharacters {


    public static void main(String[] args) {
        String s = "aabacbebebe";
        int k = 2;

        System.out.println("Output : " + longestKSubstr(s, k));
        
    }


    public static int longestKSubstr(String s, int k){

        int low = 0;
        int strLen = s.length();
        int maxLen = -1;
        Map<Character, Integer> freq = new HashMap<>();


        for(int high = 0; high < strLen; high++){

            char c = s.charAt(high);
            freq.put(c, freq.getOrDefault(c, 0)+1);

            while(freq.size() > k){
                char leftChar = s.charAt(low);
                freq.put(leftChar, freq.get(leftChar)-1);

                if(freq.get(leftChar) == 0){
                    freq.remove(leftChar);
                }
                low++;

            }


            if(freq.size() == k){
                maxLen = Math.max(maxLen, high - low + 1);
            }

        }



        return maxLen;
    }
    
}
