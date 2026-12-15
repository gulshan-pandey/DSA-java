package DSA.arrays;
public class MaxConsecutiveOnes {
  
    /*
     * Given a binary array nums, return the maximum number of consecutive 1's in the array.
     */
    
}





/*
NOTES & INTUITION (Single pass running counter):
- `counting` = length of the current run of 1s; reset to 0 on a 0 after
  saving it into the best `count`.
- Gotcha (as their comment says): if the array ends with 1s, the else branch
  never fires for the last run -> must take Math.max once more at return.
  Alternative: update max inside the if-branch every time.
- Time: O(n), Space: O(1).
*/
class Solution {        // classic approach but optimal one
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int counting=0;

        for(int i =0; i<nums.length; i++){
            if(nums[i]==1){
                counting++;
            }else{
                count= Math.max(count,counting);
                counting=0;
            }
        }
        return count= Math.max(count,counting);         // in this line the Math.max is necessary bcz if the else condition dont run at the last step, the previous value of the count will be return and the error will occur
    }
}



