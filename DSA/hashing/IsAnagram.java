package DSA.hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class IsAnagram {
    /*
    NOTES & INTUITION (Sort both + compare):
    - Two strings are anagrams iff they have the same chars with the same counts,
      i.e. their sorted char arrays are identical.
    - Arrays.equals also handles different lengths (returns false).
    - if/else can simply be `return Arrays.equals(char1, char2);`.
    - Time: O(n log n), Space: O(n) for the char arrays.
    - Alt: int[26] count array (++ for s, -- for t, all zero?) -> O(n), O(1).
    */
    public boolean isAnagram(String s, String t) {
        
        char[] char1 = s.toCharArray();
        char[] char2 = t.toCharArray();
        Arrays.sort(char1);
        Arrays.sort(char2);
        if(Arrays.equals(char1, char2)){
            return true;
        }
        else return false;
    }



    public static void main(String[] args) {
        int[] arr = {1,2,3,2,4,2,4,6,2,6,2,7,8,4,8,3};
        frequency.count(arr);
    }
}





// to calculate the frequency of the element of the array using hashmaps

/*
NOTES & INTUITION (HashMap frequency count + max entry):
- map: element -> count. containsKey ? count+1 : 1
  (shorter: map.put(x, map.getOrDefault(x, 0) + 1) or map.merge(x, 1, Integer::sum)).
- Iterate map.entrySet() to find the entry with the largest value = most frequent element.
- Ties: strict `>` keeps the first one seen in HashMap iteration order (not array order).
- Commented stream version: entrySet().stream().max(comparingByValue()).
- Time: O(n), Space: O(k) where k = distinct elements.
*/
class frequency{
    
    public static void count(int[] arr){
      
        Map <Integer,Integer> map = new HashMap<>();
        for(int i =0; i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }

        System.out.println(map);
        //System.out.println("the most frequent element is : "+ map.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey());    //using stream


        int fre = 0;
        int key = 0;
        for(var e : map.entrySet()){       // traversing through the map's entryset(each entries)
            if(e.getValue()>fre){
                fre = e.getValue();
                key = e.getKey() ;
            }
        }
        System.out.println("the most frequent element is : "+ key +  "  and its occurence is : " + fre);
    }
}



