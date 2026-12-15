package DSA.greedy;

import java.util.Arrays;

public class JobSequencingProblem {
    
    /**
     * Given a set of n jobs where each jobi has a deadline and profit associated with it.

        Each job takes 1 unit of time to complete and only one job can be scheduled at a time. We earn the profit associated with a job if and only if the job is completed by its deadline.

        Find the number of jobs done and the maximum profit.

        Note: Jobs will be given in the form (Jobid, Deadline, Profit) associated with that Job. Deadline of the job is the time on or before which job needs to be completed to earn the profit.

        Examples :

        Input: Jobs = [[1,4,20],[2,1,1],[3,1,40],[4,1,30]]
        Output: 2 60
        Explanation: Job1 and Job3 can be done with maximum profit of 60 (20+40).


        Input: Jobs = [[1,2,100],[2,1,19],[3,2,27],[4,1,25],[5,1,15]]
        Output: 2 127
        Explanation: 2 jobs can be done with maximum profit of 127 (100+27).
     */
}






/*
NOTES & INTUITION (Greedy: highest profit first, latest free slot):
- Sort jobs by profit descending. Each job takes 1 unit, so put it in the LATEST
  free slot <= its deadline -> keeps earlier slots open for jobs with tighter deadlines.
- ans[] = timeline of size maxDeadline+1 (slot 0 unused), -1 = free, else job index.
- If no free slot found for a job, it's skipped.
- `Job` class is provided by the GFG driver (not defined in this file).
- Time: O(n log n + n * maxDeadline), Space: O(maxDeadline).
- Faster: DSU (disjoint set) to find the latest free slot in ~O(1).
*/
// class Solution
// {
//     //Function to find the maximum profit and the number of jobs done.
//     int[] JobScheduling(Job arr[], int n)
//     {
//         // Your code here
//         Arrays.sort(arr, (a, b) -> Integer.compare(b.profit, a.profit));
//          int maxDeadline = 0;
          
//         for (Job job : arr) {
//             maxDeadline = Math.max(maxDeadline, job.deadline);
//         }
        
//         int []ans = new int [maxDeadline +1];
//         Arrays.fill(ans,-1);
        
//         int profit =0;
//         int jobs=0;
        
//         for(int i =0; i<n; i++){
//             for(int j=Math.min(maxDeadline,arr[i].deadline); j>0; j--){
//                 if(ans[j]==-1){
//                     ans[j]= i;
//                     jobs++;
//                     profit+=arr[i].profit;
//                     break;
//                 }
//             }
//         }

//         return new int[]{jobs,profit};
//     }
// }






// more optimized

/*
NOTES & INTUITION (Same greedy, boolean[] timeline):
- Identical logic; boolean[] scheduled replaces the int[] + fill(-1) (we never
  needed which job sits in a slot, only whether it's taken).
- Saves the Arrays.fill pass and memory; complexity is the same.
- Time: O(n log n + n * maxDeadline), Space: O(maxDeadline).
*/
// class Solution {
//     // Function to find the maximum profit and the number of jobs done.
//     int[] JobScheduling(Job arr[], int n) {
//         // Sorting jobs by decreasing order of profit
//         Arrays.sort(arr, (a, b) -> Integer.compare(b.profit, a.profit));

//         // Find the maximum deadline to create the timeline array
//         int maxDeadline = 0;
//         for (Job job : arr) {
//             maxDeadline = Math.max(maxDeadline, job.deadline);
//         }

//         // Initialize a timeline to track scheduled jobs (up to max deadline)
//         boolean[] scheduled = new boolean[maxDeadline + 1];

//         int totalProfit = 0, totalJobs = 0;

//         // Iterate through jobs, scheduling the highest-profit ones first
//         for (int i = 0; i < n; i++) {
//             // Find the latest available slot before or on job's deadline
//             for (int j = Math.min(maxDeadline, arr[i].deadline); j > 0; j--) {
//                 if (!scheduled[j]) {
//                     // Schedule the job
//                     scheduled[j] = true;
//                     totalJobs++;
//                     totalProfit += arr[i].profit;
//                     break;
//                 }
//             }
//         }

//         return new int[]{totalJobs, totalProfit};
//     }
// }
