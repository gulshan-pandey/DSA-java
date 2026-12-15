package DSA.arrays;

public class  MajorityElement {
    
    /*
     * Given an array nums of size n, return the majority element.

        The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.

        

        Example 1:

        Input: nums = [3,2,3]
        Output: 3
        Example 2:

        Input: nums = [2,2,1,1,1,2,2]
        Output: 2
     * 
     */
}




/*
NOTES & INTUITION (Sorting, pick middle):
- Majority element appears > n/2 times, so after sorting it must cover the
  middle index n/2 whatever its position in the array.
- Relies on the guarantee that a majority element exists.
- Time: O(n log n), Space: O(1) extra (mutates input; sort may use O(log n)).
*/
// class Solution {                              //  sorting    ---->   nlogn --- O(1)
//     public int majorityElement(int[] nums) {
//         Arrays.sort(nums);
//         return nums[nums.length/2];
//     }
// }




/*
NOTES & INTUITION (HashMap counting with early return):
- Count frequencies; the moment some count exceeds n/2, return that element.
- Early exit means we may not scan the whole array.
- -1 is unreachable given the "majority always exists" guarantee.
- Note: the inline comment says nlogn, but a HashMap gives O(n) average time
  and O(n) space.
*/
// class Solution {                   //    hashmap  ----> nlongn --- nlogn
//     public int majorityElement(int[] nums) {
//         var map = new HashMap<Integer, Integer>();
//         int majority = nums.length/2;
//         for(int elem : nums){
//             map.put(elem,map.getOrDefault(elem,0)+1);
//             if(map.get(elem)>majority)return elem;
//         }
//         return -1;
//     }
// }



//boyer moore's voting algo -->  Maintain a candidate and a count: it increments the count for matching elements, decrements for mismatches, and resets the candidate when the count reaches zero, ensuring that the final candidate is the majority element if one exists.

// O(n) time and O(1) space

/*
NOTES & INTUITION (Boyer-Moore voting):
- Think of it as pairing off: every non-majority element can cancel at most one
  majority element, and majority has > n/2 votes, so it survives as `num`.
- Same value -> count++, different -> count--; when count hits 0, the current
  element becomes the new candidate with count = 1.
- `count>0` check is always true here (count is reset to 1 right after it
  hits 0), so this is equivalent to the generalized version below.
- Only valid because majority is guaranteed; otherwise a 2nd pass must verify.
- Time: O(n), Space: O(1).
*/
class Solution {
    public int majorityElement(int[] nums) {
        int num =nums[0];
        int count=1;
        for(int i=1; i<nums.length; i++){
            if(num!=nums[i]&&count>0) count--;
            else if(num==nums[i]) count++;
            if (count==0) {
                num=nums[i] ;
                count=1;
            }
        }
        return num;
    }
}


//generalized way of moore's vote algorithm

/*
NOTES & INTUITION (Boyer-Moore voting, clean form):
- if nums[i] == candidate -> count++, else count--; at count == 0 switch the
  candidate to nums[i] and reset count to 1.
- Simpler condition than the version above, same behaviour.
- Edge: single element array -> returns nums[0].
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public int majorityElement(int[] nums) {
//         int num = nums[0];
//         int count = 1;

//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] == num) {
//                 count++;
//             } else {
//                 count--;
//             }

//             if (count == 0) {
//                 num = nums[i]; // Update the candidate
//                 count = 1; // Reset count for the new candidate
//             }
//         }
        
//         return num;
//     }
// }
