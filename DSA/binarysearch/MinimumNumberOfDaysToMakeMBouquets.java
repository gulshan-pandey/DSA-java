package DSA.binarysearch;

public class MinimumNumberOfDaysToMakeMBouquets {
    /**
     * 
     * You are given an integer array bloomDay, an integer m and an integer k.

        You want to make m bouquets. To make a bouquet, you need to use k adjacent flowers from the garden.

        The garden consists of n flowers, the ith flower will bloom in the bloomDay[i] and then can be used in exactly one bouquet.

        Return the minimum number of days you need to wait to be able to make m bouquets from the garden. If it is impossible to make m bouquets return -1.

        

        Example 1:

        Input: bloomDay = [1,10,3,10,2], m = 3, k = 1
        Output: 3
        Explanation: Let us see what happened in the first three days. x means flower bloomed and _ means flower did not bloom in the garden.
        We need 3 bouquets each should contain 1 flower.
        After day 1: [x, _, _, _, _]   // we can only make one bouquet.
        After day 2: [x, _, _, _, x]   // we can only make two bouquets.
        After day 3: [x, _, x, _, x]   // we can make 3 bouquets. The answer is 3.
        
        
        Example 2:

        Input: bloomDay = [1,10,3,10,2], m = 3, k = 2
        Output: -1
        Explanation: We need 3 bouquets each has 2 flowers, that means we need 6 flowers. We only have 5 flowers so it is impossible to get the needed bouquets and we return -1.
        
        
        Example 3:

        Input: bloomDay = [7,7,7,7,12,7,7], m = 2, k = 3
        Output: 12
        Explanation: We need 2 bouquets each should have 3 flowers.
        Here is the garden after the 7 and 12 days:
        After day 7: [x, x, x, x, _, x, x]
        We can make one bouquet of the first three flowers that bloomed. We cannot make another bouquet from the last three flowers that bloomed because they are not adjacent.
        After day 12: [x, x, x, x, x, x, x]
        It is obvious that we can make two bouquets in different ways.
     * 
     */
}



/*
NOTES & INTUITION (binary search on the answer = day):
- If we can make m bouquets by day d, we can also by any day > d (monotonic) ->
  binary search for the smallest feasible day in [min bloom, max bloom].
- canbe(day): scan left to right counting consecutive bloomed flowers (<= day);
  a non-bloomed flower resets the streak; every k in a row = 1 bouquet, reset.
- Impossible if m*k > n -> return -1 up front. Gotcha: m*k can overflow int
  (m up to 1e6, k up to 1e5) -> use (long) m * k.
- BUG NOTE: `min = Math.min(min, i)` is commented out, so min stays
  Integer.MAX_VALUE, the while loop never runs, and it returns MAX_VALUE.
  Low should be the min bloom day (or 1) for this to work.
- Time: O(n log(maxDay)), Space: O(1).
*/
class Solution {
    public int minDays(int[] arr, int m, int k) {
        int n = arr.length;
        
        if(m*k>n || m>n || k>n) return -1;
        int min = Integer.MAX_VALUE;
        int max = 1;                    //can also be int max = Integer.MIN_VALUE;
        for(int i : arr){
            // min = Math.min(min, i);
            max = Math.max(max,i);
        }
        while(min<=max){
            int mid = min+(max-min)/2;
            
            if(canbe(mid,arr,k,m)){
                max=mid-1;
            }else{
                min = mid+1;
            }

        }

        return min;

        
    }

    public boolean canbe(int target, int [] arr, int k , int m){
        int temp =0;
        int count =0;
        for(int i =0; i<arr.length; i++){
            if(arr[i]<=target){
                temp++;
            }else{
                temp=0;             // if array is non continuous then set temp to 0
            }
            if(temp ==k){
                count++;
                temp=0;
            }
            if(count==m){
                return true;
            }

        }
        return false;
    }
}



