package DSA.binarysearch;

public class KokoEatingBananas {
    /**
     * 
     * Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas. The guards have gone and will come back in h hours.

        Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.

        Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.

        Return the minimum integer k such that she can eat all the bananas within h hours.

        

        Example 1:

        Input: piles = [3,6,7,11], h = 8
        Output: 4


        Example 2:

        Input: piles = [30,11,23,4,20], h = 5
        Output: 30


        Example 3:

        Input: piles = [30,11,23,4,20], h = 6
        Output: 23
 
     */
}

// similar to https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/

/*
NOTES & INTUITION (Binary search on answer k):
- Hours needed is monotonic: bigger speed k -> fewer hours. So search k in
  [1, max(pile)] for the smallest k with hours <= h.
- canBe(mid) true -> try smaller (high = mid-1), else low = mid+1; `low` ends at
  the first feasible k.
- ceil(pile/mid) via integer trick (pile + mid - 1) / mid, no doubles.
- Early return when total > h avoids extra work and int overflow of total.
- Note: low = min(low, i) is a no-op (low starts at 1, piles >= 1).
- Time: O(n log maxPile), Space: O(1).
*/
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int high =Integer.MIN_VALUE;
        int low =1;

        for(int i: piles){
            high=Math.max(high,i);
            low=Math.min(low,i);
        }

        while(low<=high){
            int mid = low+(high-low)/2;

            if(canBe(mid,piles,h)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return low;

    }

    boolean canBe(int mid , int[]arr, int satisfy){
        int total=0;
         for(int i : arr){
            total+= ((i + mid - 1) / mid);    // Math.ceil thing
        
        if (total > satisfy) { 
                return false;
            }
        } 
                return true;
    }
}