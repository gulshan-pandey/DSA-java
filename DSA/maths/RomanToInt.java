package DSA.maths;
import java.util.HashMap;
import java.util.Map;


/*
NOTES & INTUITION (rewrite subtractive pairs, then just add):
- Only 6 subtractive forms exist: IV, IX, XL, XC, CD, CM. Replace each with its
  purely additive spelling (IV -> IIII, IX -> VIIII, ...), so afterwards
  every symbol just adds its value.
- Then sum the value of each char via the map.
- Caveats: HashMap with String keys is rebuilt on every call and each
  replace() creates a new String -> correct but slow-ish constant factors.
  Method is `static` (still works when LeetCode calls it on an instance).
- Time: O(n), Space: O(n) for the rewritten strings.
*/
class Solution{
    public static int romanToInt(String s) {
        Map<String, Integer> map = new HashMap<>();
        int sum = 0;
        map.put("I", 1);
        map.put("V", 5);
        map.put("X", 10);
        map.put("L", 50);
        map.put("C", 100);
        map.put("D", 500);
        map.put("M", 1000);
        s = s.replace("IV", "IIII");
        s = s.replace("IX", "VIIII");
        s = s.replace("XL", "XXXX");
        s = s.replace("XC", "LXXXX");
        s = s.replace("CD", "CCCC");
        s = s.replace("CM", "DCCCC");
        for (int i = 0; i < s.length(); i++) {
            String value = String.valueOf(s.charAt(i));       // of Character.toString(s.charAt(i));
            sum = sum + (map.get(value));
        }
        return sum;
    }


}



// more optimized
/*
NOTES & INTUITION (scan right -> left, subtract if smaller):
- In Roman numerals a smaller symbol BEFORE a larger one is subtracted (IV=4).
- Going from the right, keep `prev` = largest value added so far; if the
  current symbol is smaller than prev, subtract it, else add it and update prev.
- int[128] indexed by the char itself (ASCII) = super fast lookup, no map.
- Time: O(n), Space: O(1).
*/

// class Solution {
//     public int romanToInt(String s) {
//         // Map of Roman numerals to their integer values
//         int[] values = new int[128];
//         values['I'] = 1;
//         values['V'] = 5;
//         values['X'] = 10;
//         values['L'] = 50;
//         values['C'] = 100;
//         values['D'] = 500;
//         values['M'] = 1000;

//             int total =0;
//             int prev =0;
//             for(int i =s.length()-1; i>=0; i--){
//                 int currval = values[s.charAt(i)];
                
//                 if(currval<prev) total-=currval;
//                 else{
//                     total+=currval;
//                     prev=currval;
//                 }
//             }
//             return total;
//     }
// }
