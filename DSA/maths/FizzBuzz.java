package DSA.maths;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
    /*
     * Given an integer n, return a string array answer (1-indexed) where:

        answer[i] == "FizzBuzz" if i is divisible by 3 and 5.
        answer[i] == "Fizz" if i is divisible by 3.
        answer[i] == "Buzz" if i is divisible by 5.
        answer[i] == i (as a string) if none of the above conditions are true.
        

        Example 1:

        Input: n = 3
        Output: ["1","2","Fizz"]


        Example 2:

        Input: n = 5
        Output: ["1","2","Fizz","4","Buzz"]


        Example 3:

        Input: n = 15
        Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
     * 
     */
}



/*
NOTES & INTUITION (simple simulation):
- Loop i = 1..n (1-indexed answer).
- Order matters: check "divisible by 3 AND 5" (i.e. by 15) FIRST, otherwise it would hit Fizz.
- String.valueOf(i) / Integer.toString(i) converts the number.
- `var` (Java 10+) infers ArrayList<String>.
- Time: O(n), Space: O(n) for the output list.
*/
class Solution {
    public List<String> fizzBuzz(int n) {
      
        var list = new ArrayList<String>();
        for(int i=1;i<=n;i++){
            if(i%3==0 && i%5==0)list.add("FizzBuzz");
            else if(i%3==0)list.add("Fizz");
            else if(i%5==0) list.add("Buzz");
            else {
            list.add(String.valueOf(i));         //Integer.toString(i)   can also be used
            }
        }
        return list;
    }
}