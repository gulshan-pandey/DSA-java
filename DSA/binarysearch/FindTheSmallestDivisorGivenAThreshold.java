package DSA.binarysearch;

public class FindTheSmallestDivisorGivenAThreshold {
    /**
     * 
     * Given an array of integers nums and an integer threshold, we will choose a positive integer divisor, divide all the array by it, and sum the division's result. Find the smallest divisor such that the result mentioned above is less than or equal to threshold.

        Each result of the division is rounded to the nearest integer greater than or equal to that element. (For example: 7/3 = 3 and 10/2 = 5).

        The test cases are generated so that there will be an answer.

        

        Example 1:

        Input: nums = [1,2,5,9], threshold = 6
        Output: 5
        Explanation: We can get a sum to 17 (1+2+5+9) if the divisor is 1. 
        If the divisor is 4 we can get a sum of 7 (1+1+2+3) and if the divisor is 5 the sum will be 5 (1+1+1+2). 
        Example 2:

        Input: nums = [44,22,33,11,1], threshold = 5
        Output: 44
     */
}




//BRUTE FORCE

/*
NOTES & INTUITION (brute force, try every divisor):
- Divisor range is 1..max(nums): at divisor = max every ceil(num/d) is 1, the smallest sum.
- Try d = 1, 2, ... and return the first d whose sum of ceilings <= threshold.
- Ceil trick without doubles: (num + d - 1) / d.
- Time: O(max * n) -> TLE for large values, Space: O(1).
*/
// class Solution {
//     public int smallestDivisor(int[] nums, int threshold) {
//         int min =1;
//         int max = 0;
//         for(int i : nums){
//             max = Math.max(i, max);
//         }
//         for(int i=1; i<=max; i++){
//             int sum =0;
//             for(int j =0; j<nums.length; j++){
//                 sum+=((nums[j] + i - 1) / i);
//             }
//             if(sum<= threshold) return i;
//         }

//         return -1;

//     }
// }




//BINARY SEARCH ON ANSWER



/*
NOTES & INTUITION (binary search on answer):
- Monotonic: bigger divisor -> smaller (or equal) sum. So answers form F F F T T T.
- Search d in [1, max]; if sum(ceil(num/d)) <= threshold, d works -> try smaller (max = mid-1),
  else need a bigger divisor (min = mid+1). `min` ends at the first working divisor.
- isMin returns false early once total > threshold (saves time and avoids int overflow).
- Ceil without doubles: (i + divisor - 1) / divisor.
- Time: O(n * log(max)), Space: O(1).
*/
class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int min =1;
        int max = 0;
        for(int i : nums){
            max = Math.max(i, max);
        }

            while(min<= max){
                int mid = min +(max-min)/2;
                if(isMin(nums,mid,threshold)){
                    max = mid-1;
                }else{
                    min = mid+1;
                }
            }

        return min;

    }

    public boolean isMin(int[] nums, int divisor, int satisfy){
        int total =0;
        for(int i : nums){
            total+= ((i + divisor - 1) / divisor);    // Math.ceil thing
        
        if (total > satisfy) { 
                return false;
            }
        }
        return true;
    }
}