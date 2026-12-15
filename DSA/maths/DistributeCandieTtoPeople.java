package DSA.maths;
public class DistributeCandieTtoPeople {
    /**
     * We distribute some number of candies, to a row of n = num_people people in the following way:

        We then give 1 candy to the first person, 2 candies to the second person, and so on until we give n candies to the last person.

        Then, we go back to the start of the row, giving n + 1 candies to the first person, n + 2 candies to the second person, and so on until we give 2 * n candies to the last person.

        This process repeats (with us giving one more candy each time, and moving to the start of the row after we reach the end) until we run out of candies.  The last person will receive all of our remaining candies (not necessarily one more than the previous gift).

        Return an array (of length num_people and sum candies) that represents the final distribution of candies.

        

        Example 1:

        Input: candies = 7, num_people = 4
        Output: [1,2,3,1]
        Explanation:
        On the first turn, ans[0] += 1, and the array is [1,0,0,0].
        On the second turn, ans[1] += 2, and the array is [1,2,0,0].
        On the third turn, ans[2] += 3, and the array is [1,2,3,0].
        On the fourth turn, ans[3] += 1 (because there is only one candy left), and the final array is [1,2,3,1].
        
        
        Example 2:

        Input: candies = 10, num_people = 3
        Output: [5,2,3]
        Explanation: 
        On the first turn, ans[0] += 1, and the array is [1,0,0].
        On the second turn, ans[1] += 2, and the array is [1,2,0].
        On the third turn, ans[2] += 3, and the array is [1,2,3].
        On the fourth turn, ans[0] += 4, and the final array is [5,2,3].
     */
}



/*
NOTES & INTUITION (Round-by-round simulation):
- In round `level / n`, person i gets level + i + 1 candies (level grows by
  n each full round), i.e. gifts 1, 2, 3, ... continue across rounds.
- Math.min(gift, candies) gives the last person only what is left.
- Return as soon as candies hits 0 (`return ans;;` - extra ; is harmless).
- Number of gifts g satisfies g(g+1)/2 ~ candies -> g ~ sqrt(2 * candies).
- Time: O(sqrt(candies) + n), Space: O(n) for the output.
*/
class Solution {
    public int[] distributeCandies(int candies, int n) {
        int [] ans = new int[n];
        int level=0;
        
        while(true){
            for(int i=0; i<ans.length; i++){
                int minus = Math.min(level+i+1,candies);
                
                ans[i] +=(minus);
                candies-=minus;
                if(candies==0) return ans;;
            }
            level+=ans.length;
        }
        
    }
}



/*
NOTES & INTUITION (Single counter simulation with i % num_people):
- currentCandycount = 1, 2, 3, ... is the next gift; i % num_people picks
  the person, wrapping around automatically.
- If not enough candies left, give the remainder and stop (candies = 0).
- Cleaner than nested loops: one while loop, no level variable.
- Time: O(sqrt(candies) + n), Space: O(n) for the output.
*/
// class Solution {
//     public int[] distributeCandies(int candies, int num_people) {
//         int [] arr=new int [num_people];
//         int currentCandycount=1;
//         int i=0;
//         while(candies>0)
//         {
//             if(candies>=currentCandycount)
//             {
//                 arr[i%num_people]+=currentCandycount;
//                 candies-=currentCandycount;
//             }   
//             else
//             {
//                 arr[i%num_people]+=candies;
//                 candies=0;
//             }
//             currentCandycount++;
//             i++;
//         }
//         return arr;
//     }
// }