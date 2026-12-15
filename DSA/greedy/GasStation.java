package DSA.greedy;
public class GasStation {
    
    /**
     * There are n gas stations along a circular route, where the amount of gas at the ith station is gas[i].

        You have a car with an unlimited gas tank and it costs cost[i] of gas to travel from the ith station to its next (i + 1)th station. You begin the journey with an empty tank at one of the gas stations.

        Given two integer arrays gas and cost, return the starting gas station's index if you can travel around the circuit once in the clockwise direction, otherwise return -1. If there exists a solution, it is guaranteed to be unique.

        

        Example 1:

        Input: gas = [1,2,3,4,5], cost = [3,4,5,1,2]
        Output: 3
        Explanation:
        Start at station 3 (index 3) and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
        Travel to station 4. Your tank = 4 - 1 + 5 = 8
        Travel to station 0. Your tank = 8 - 2 + 1 = 7
        Travel to station 1. Your tank = 7 - 3 + 2 = 6
        Travel to station 2. Your tank = 6 - 4 + 3 = 5
        Travel to station 3. The cost is 5. Your gas is just enough to travel back to station 3.
        Therefore, return 3 as the starting index.
        Example 2:

        Input: gas = [2,3,4], cost = [3,4,3]
        Output: -1
        Explanation:
        You can't start at station 0 or 1, as there is not enough gas to travel to the next station.
        Let's start at station 2 and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
        Travel to station 0. Your tank = 4 - 3 + 2 = 3
        Travel to station 1. Your tank = 3 - 3 + 3 = 3
        You cannot travel back to station 2, as it requires 4 unit of gas but you only have 3.
        Therefore, you can't travel around the circuit once no matter where you start.
 
     * 
     */
}


// tutorial -> https://www.youtube.com/watch?v=tcOcmNHFTTM



// Brute force


/*
NOTES & INTUITION (brute force, simulate from every start):
- For each start j, walk n stations circularly using (i + j) % n.
- At each station: fill gas, and if tank >= cost to the next station, pay and continue,
  else this start fails (break).
- First start that completes the full loop is the answer (guaranteed unique).
- Time: O(n^2) -> TLE on big inputs, Space: O(1).
*/
// class Solution {
//     public int canCompleteCircuit(int[] gas, int[] cost) {
//         int n =gas.length;
        
//         for( int j=0; j<gas.length; j++){
//              int ggas=0;                     // gas in the journey
//              boolean can=true;
//             for(int i =0; i<n; i++){
//                int temp = (i+j)%n;      // Circular traversal
//                 ggas+=gas[temp];
//                 if(ggas>=cost[temp]){
//                     ggas-=cost[temp];    // Subtract the cost of moving to the next station
//                     continue;
//                 }else{
//                     can=false;
//                     break;
//                 } 
//             }
//                 if(can) return j;
//         }
//         return -1;
//     }
// }









// Optimized


/*
NOTES & INTUITION (greedy one pass):
- If sum(gas) < sum(cost) no start can work -> -1. Otherwise a solution exists.
- Track currentGas from the candidate start. If it goes negative at i, then NO station
  between the start and i can be a start either (they would arrive with even less gas),
  so jump the candidate to i+1 and reset currentGas = 0.
- The last candidate left is the answer when totalGas >= totalCost.
- Time: O(n), Space: O(1).
*/
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0; // Total gas available
        int totalCost = 0; // Total cost required
        int currentGas = 0; // Current gas balance
        int Index = 0; // Starting index of the valid circuit
        
       
        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
            currentGas += gas[i] - cost[i];
            
            // If currentGas becomes negative, the current start index won't work
            if (currentGas < 0) {
                // Reset currentGas and set startIndex to the next station
                Index = i + 1;
                currentGas = 0;
            }
        }
        
        // Check if the total gas is sufficient to complete the circuit
        return totalGas >= totalCost ? Index : -1;
    }
}



