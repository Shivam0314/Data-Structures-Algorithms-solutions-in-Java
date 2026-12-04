package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class FruitIntoBaskets {


    public static void main(String[] args) {
        int[] fruits = {1,2,3,2,2};
        // int k = 4;

        System.out.println("Output : " + totalFruit(fruits));
        

    }

    public static int totalFruit(int[] fruits){

        int low = 0;
        int high = 0;
        int maxLen = -1;

        Map<Integer, Integer> fMap = new HashMap<>();

        for(high = 0; high < fruits.length ; high++){
            int num = fruits[high];

            fMap.put(num, fMap.getOrDefault(num,0)+1);

            if(fMap.size() > 2){
                int leftNum = fruits[low];

                fMap.put(leftNum, fMap.get(leftNum)-1);

                if(fMap.get(leftNum) == 0){
                    fMap.remove(leftNum);
                }
                low++;
            }
                maxLen = Math.max(maxLen, high-low+1);
            
            // high++;
        }


        return maxLen;
    }
    
}
