package DSA.hashing;

import java.util.Arrays;

public class OptimalPartitionOfString {


}


/*
NOTES & INTUITION (greedy + HashSet with left pointer):
- Problem (LC 2405): split s into the minimum number of substrings with all-unique chars.
- Greedy: extend the current substring as long as possible; cut only when the next
  char is already in it. Cutting later is never worse.
- On a duplicate: remove chars s[l..r-1] from the set (l moves to r) = start a new
  partition at r, count++. Then add the current char.
- count starts at 1 (the first partition always exists).
- Time: O(n) (each char added/removed once), Space: O(26) -> O(1).
*/
// class Solution {        
//     public int partitionString(String s) {
//         int l=0;
//         int count=1;
//         HashSet <Character> set = new HashSet<>();          // HashMap  can also be used
//         for(int r=0; r<s.length();r++){
//             char temp = s.charAt(r);
//             if(set.contains(temp)){
//                 while(l<r){
//                     set.remove(s.charAt(l));
//                     l++;
//                 }
//                 count++;
//             }
//             set.add(temp);
//         }
//         return count;
//     }
// }



//another approach is to clear the set whenever we encounter duplicate, and start adding new elements again.

/*
NOTES & INTUITION (greedy + HashSet clear):
- Same greedy, simpler: on a duplicate, the old partition is done -> seen.clear(),
  count++, then add the current char to start the new partition.
- No left pointer needed because we never look back into older partitions.
- Time: O(n) (clear is bounded by 26 chars), Space: O(1).
*/
// class Solution {        
//     public int partitionString(String s) {
//         int count = 1;
//         HashSet<Character> seen = new HashSet<>();         
        
//         for (int i = 0; i < s.length(); i++) {
//             char temp = s.charAt(i);
//             if (seen.contains(temp)) {
//                 // Start a new partition
//                 count++;
//                 seen.clear(); // clear the current set
//             }
//             seen.add(temp);
//         }
        
//         return count;
//     }
// }






/*
most optimal approach ----> by using array of 26 size and every index represents the respective character of string and value represents the index of that character in that string
When a character reappears within the current substring, the string is partitioned, and the count of substrings is incremented
*/

/*
NOTES & INTUITION (greedy + lastSeen index array):
- lastseen[c] = last index of char c (-1 = never seen); currstrt = start index of
  the current partition.
- If lastseen[ch] >= currstrt, ch already exists INSIDE the current partition ->
  cut here: new partition starts at i (currstrt = i), count++.
- Chars seen before currstrt belong to older partitions, so they don't matter -
  no need to clear anything.
- Always update lastseen[ch] = i.
- Time: O(n), Space: O(26) -> O(1) extra.
*/
class Solution {        
    public int partitionString(String s) {
        int count = 1;
        int[] lastseen = new int[26];
        Arrays.fill(lastseen, -1);
        int currstrt=0;
        for(int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(lastseen[ch-'a']>=currstrt){
                currstrt=i;
                count++;
            }
            lastseen[ch-'a']=i;
        }

        return count;
    }
}

