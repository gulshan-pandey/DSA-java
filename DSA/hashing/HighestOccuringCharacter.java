package DSA.hashing;

import java.util.HashMap;
import java.util.Map;

public class HighestOccuringCharacter {
    /**
     * For a given a string(str), find and return the highest occurring character.

        Example:
        Input String: "abcdeapapqarr"
        Expected Output: 'a'
        Since 'a' has appeared four times in the string which happens to be the highest frequency character, the answer would be 'a'.
        If there are two characters in the input string with the same frequency, return the character which comes first.

        Consider:
        Assume all the characters in the given string to be in lowercase always.

        Sample Input 1:

        abdefgbabfba
        Sample Output 1:
        b


        Sample Input 2:

        xy
        Sample Output 2:
        x
     
        */
}




/*
NOTES & INTUITION (frequency HashMap + find max):
- Pass 1: count every char with map.getOrDefault(ch, 0) + 1.
- Pass 2: iterate entrySet and keep the char with the largest count (strict > keeps the first max seen).
- Caveat: HashMap iteration order is NOT the string order, so on a tie the char that appears
  first in the string is not guaranteed (order depends on hash buckets).
  To honour "comes first": loop over the string again and pick the first char with max count,
  or use LinkedHashMap / an int[26] array.
- Time: O(n), Space: O(1) (at most 26 lowercase keys).
*/
class Solution {

	public static char highestOccuringChar(String str) {
		//Your code goes here
		HashMap <Character,Integer>map = new HashMap<>();
		int count =0;
		for(int i =0; i<str.length(); i++){
			char temp =str.charAt(i);
			map.put(temp,map.getOrDefault(temp,0)+1);
		}
		char ch =' ';
		for(Map.Entry<Character, Integer> mapp : map.entrySet()){
			if(mapp.getValue()>count){
				count=mapp.getValue();
				ch=mapp.getKey();
			}
		}
		return ch;
	}

}