package DSA.bitmanipulation;

public class  NumberOfStepsToReduceANumberToZero{
/**
 * Given an integer num, return the number of steps to reduce it to zero.

In one step, if the current number is even, you have to divide it by 2, otherwise, you have to subtract 1 from it.

 

Example 1:

Input: num = 14
Output: 6
Explanation: 
Step 1) 14 is even; divide by 2 and obtain 7. 
Step 2) 7 is odd; subtract 1 and obtain 6.
Step 3) 6 is even; divide by 2 and obtain 3. 
Step 4) 3 is odd; subtract 1 and obtain 2. 
Step 5) 2 is even; divide by 2 and obtain 1. 
Step 6) 1 is odd; subtract 1 and obtain 0.
Example 2:

Input: num = 8
Output: 4
Explanation: 
Step 1) 8 is even; divide by 2 and obtain 4. 
Step 2) 4 is even; divide by 2 and obtain 2. 
Step 3) 2 is even; divide by 2 and obtain 1. 
Step 4) 1 is odd; subtract 1 and obtain 0.
Example 3:

Input: num = 123
Output: 12
 */
}


/*
NOTES & INTUITION (simple recursion / simulation):
- Just simulate: even -> num/2, odd -> num-1, counting steps until num == 0.
- helper carries `count` as an accumulator (tail-recursive style); base case
  num == 0 returns the accumulated count (num = 0 -> 0 steps).
- Bit view: answer = (number of bits) + (number of 1 bits) - 1, for num > 0
  (each 1 bit costs a subtract, each shift costs a divide).
- Time: O(log num), Space: O(log num) recursion stack (a loop would be O(1)).
*/
class Solution {
    public int numberOfSteps(int num) {
        
        int count =0;
        return helper(num,count);
    }

    public int helper(int num, int count){

        if(num==0) return count;
        if(num%2==0) return helper(num/2,count+1);
        else{
            return helper(num-1,count+1);
        }
    }
}