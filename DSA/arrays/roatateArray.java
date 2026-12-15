package DSA.arrays;

public class roatateArray {
    // Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
    

    
// Input: nums = [1,2,3,4,5,6,7], k = 3
// Output: [5,6,7,1,2,3,4]
}






// brute force           can give error for larger values

/*
NOTES & INTUITION (Brute force - rotate by 1, k times):
- Each round saves the last element, shifts everything right by one, puts it at 0.
- `k = k % nums.length` is commented out -> for k > n it does useless full cycles.
- Time: O(n*k) -> TLE for large k/n ("error for larger values"), Space: O(1).
*/
//class Solution {
//    public void rotate(int[] nums, int k) {
//        // k = k % nums.length;
//        for(int i =0; i<k;i++){
//            int temp = nums[nums.length-1];
//            for(int j=nums.length-1; j>0;j--){
//                nums[j] = nums[j-1];
//            }
//            nums[0]=temp;
//        }
//    }
//}






// better than brute force
// the idea is to reverse the whole array and then reverse the first k elements and then reverse the rest of the elements

/*
NOTES & INTUITION (Reversal trick with 3 separate helpers):
- Right rotate by k = reverse whole array, then reverse first k, then reverse rest.
  e.g. [1..7],k=3 -> [7654321] -> [567|4321] -> [567|1234].
- k % n first: rotating by n is a no-op, and k may exceed n.
- Swap uses arithmetic (a=a+b; b=a-b; a=a-b): works in Java even if a+b overflows
  (wrap-around cancels), but only because left != right is guaranteed.
- Three near-identical helpers -> generalised as rev(arr, left, right) below.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public void rotate(int[] nums, int k) {
//         k = k % nums.length;
//         rev(nums);
//         revk(nums, k);
//         revrest(nums,k);


//     }

//     public void rev(int[] arr){
//         int left =0;
//         int right =arr.length-1;
//         while(right>left){
//             arr[left] = arr[left] + arr[right];
//             arr[right]= arr[left] - arr[right];
//             arr[left] = arr[left]- arr[right];
//             left++;
//             right--;
//         }
//     }

//     public void revk(int[] arr, int k){
   
//             int left =0;
//         int right = k-1;
//         while(right>left){
//             arr[left] = arr[left] + arr[right];
//             arr[right]= arr[left] - arr[right];
//             arr[left] = arr[left]- arr[right];
//             left++;
//             right--;
        
//         }
//     }

//     public void revrest(int[] arr, int k){
    
//             int left =k;
//             int right = arr.length -1;
//             while(right>left){
//                 arr[left] = arr[left] + arr[right];
//                 arr[right]= arr[left] - arr[right];
//                 arr[left] = arr[left]- arr[right];
//                 left++;
//                 right--;
            
//             }
//         }

// }








// optimised approach

/*
NOTES & INTUITION (Reversal trick, single rev(left, right) + temp swap):
- reverse(0, n-1), reverse(0, k-1), reverse(k, n-1) -> array rotated right by k.
- Why: after the full reverse the last k elements are at the front but backwards;
  reversing each part separately fixes their internal order.
- k = k % n handles k >= n; k == 0 -> rev(0, -1) does nothing.
- Time: O(n), Space: O(1) -> best approach.
*/
// class Solution {
//     public void rotate(int[] nums, int k) {
//         k = k % nums.length;
//         rev(nums, 0, nums.length - 1);
//         rev(nums, 0, k - 1);
//         rev(nums, k, nums.length - 1);
//     }

//     public void rev(int[] arr, int left, int right) {
//         while (right > left) {
//             int temp = arr[left];                   
//             arr[left] = arr[right];
//             arr[right] = temp;
//             left++;
//             right--;
//         }
//     }
// }





/*
NOTES & INTUITION (Reversal trick with arithmetic swap):
- Same 3-reversal idea as above; only the swap differs: a=a+b, b=a-b, a=a-b
  (no temp variable).
- Overflow in a+b is harmless in Java (two's complement wrap-around cancels out),
  but it's less readable and not faster than a temp swap; XOR swap is the other variant.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public void rotate(int[] nums, int k) {
//         k = k % nums.length;
//         rev(nums,0,nums.length-1);
//         rev(nums,0, k-1);
//         rev(nums,k,nums.length-1);


//     }

//     public void rev(int[] arr, int left ,int right){
      
//         while(right>left){
//             arr[left] = arr[left] + arr[right];           // arithmatic reversal
//             arr[right]= arr[left] - arr[right];
//             arr[left] = arr[left]- arr[right];
//             left++;
//             right--;
//         }
//     }

// }






//another optimal approach

/*
NOTES & INTUITION (Extra temp array):
- The last k elements (from index n-k) go first, then the first n-k elements;
  finally copy temp back into nums (problem wants in-place modification).
- Equivalent formula: temp[(i + k) % n] = nums[i].
- Time: O(n), Space: O(n) -> simpler but uses extra memory vs the reversal trick.
*/
// class Solution {
//     public void rotate(int[] nums, int k) {

//         k = k % nums.length;

//         int[] temp = new int[nums.length];

//         int j = 0;

//         for (int i = nums.length - k; i < nums.length; i++) {

//             temp[j] = nums[i];
//             j++;

//         }

//         for (int i = 0; i < nums.length - k; i++) {

//             temp[j] = nums[i];
//             j++;

//         }
//         for (int i = 0; i < nums.length; i++) {
//             nums[i] = temp[i];
//         }

//     }
// }