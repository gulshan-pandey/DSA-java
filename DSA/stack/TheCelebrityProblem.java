package DSA.stack;
public class TheCelebrityProblem {

    /**
     *    https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
     * 
     * A celebrity is a person who is known to all but does not know anyone at a party. A party is being organized by some people.  A square matrix mat is used to represent people at the party such that if an element of row i and column j is set to 1 it means ith person knows jth person. You need to return the index of the celebrity in the party, if the celebrity does not exist, return -1.

        Note: Follow 0-based indexing.

        Examples:

        Input: mat[][] = [[0 1 0],
                        [0 0 0], 
                        [0 1 0]]
        Output: 1
        Explanation: 0th and 2nd person both know 1. Therefore, 1 is the celebrity. 


        Input: mat[][] = [[0 1],
                        [1 0]]
        Output: -1
        Explanation: The two people at the party both know each other. None of them is a celebrity.
     */
}


// NOTE : there can be only one celebrity
// Brute force
/*
NOTES & INTUITION (Brute force - in-degree / out-degree counting):
- Treat mat as a graph: Iknow[i] = out-degree, knowsme[j] = in-degree.
- Celebrity: knows nobody (Iknow == 0) and known by everyone else (knowsme == n-1).
- Skip i == j (diagonal) so self-knowledge doesn't count.
- NOTE: the method signature line is missing here (the body sits directly in
  the class), so this won't compile if uncommented as-is.
- Time: O(n^2), Space: O(n).
*/
// class Solution {
// int [] knowsme= new int[mat.length];
//         int [] Iknow= new int[mat.length];
    
    
//         for(int i =0; i<mat.length; i++){
//             for(int j = 0; j<mat[0].length;j++){
//                 if(i==j) continue;
//                 if(mat[i][j]==1){
//                     Iknow[i]+=1;
//                     knowsme[j]+=1;
//                 }
//             }
            
            
//         }
//         for(int i =0; i<Iknow.length; i++){
//             if((Iknow[i]==0) && (knowsme[i] == mat.length-1)) return i;
//         }
        
//         return -1;
//     }
// }

/*
NOTES & INTUITION (Candidate elimination + verify):
- One comparison eliminates one person: if candidate knows i -> candidate is not
  a celebrity, so i becomes the candidate; if not -> i is not a celebrity
  (candidate doesn't know i, but everyone must know the celeb).
- After one pass only the survivor CAN be the celebrity, but it's not guaranteed
  -> isCelebrity() checks: knows nobody (row all 0) and known by all (column all 1).
- There can be at most one celebrity.
- Time: O(n) (n-1 eliminations + 2n checks), Space: O(1).
*/
class Solution {
    // Function to find if there is a celebrity in the party or not.
    public int celebrity(int mat[][]) {
        int n = mat.length;
        int candidate = 0;

        // Step 1: Find a potential candidate
        for (int i = 1; i < n; i++) {
            // If candidate knows i, then candidate can't be celebrity
            if (mat[candidate][i] == 1) {
                candidate = i;
            }
        }

        // Step 2: Verify the candidate
        if (isCelebrity(mat, candidate)) {
            return candidate;
        }

        return -1;
    }

    // Helper function to verify if a person is a celebrity
    private boolean isCelebrity(int[][] mat, int idx) {
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            if (i == idx) continue;

            // Celebrity should not know i
            if (mat[idx][i] == 1) return false;

            // Everyone should know celebrity
            if (mat[i][idx] == 0) return false;
        }

        return true;
    }
}





/*
NOTES & INTUITION (Two pointers top/down elimination):
- top knows down -> top is not celeb (top++). down knows top -> down is not celeb
  (down--). Neither knows the other -> neither is known by everyone -> drop both.
- When top == down a single candidate remains; top > down -> everyone eliminated -> -1.
- Final loop verifies: mat[top][i] == 0 (knows nobody) and mat[i][top] == 1 (known by all).
- Time: O(n), Space: O(1).
*/
//optimized-------> tutorial  https://youtu.be/cEadsbTeze4?si=cT9ha6O_NjkvuiOd



// class Solution {
//     // Function to find if there is a celebrity in the party or not.
    
//     public int celebrity(int mat[][]) {
//         int n = mat.length;
//         int top =0;
//         int down = n-1;
        
//         while(top<down){
            
//             if(mat[top][down]==1){      //does the top knows down?
//                 top++;
//             } else if(mat[down][top]==1){       //does the down knows top?
//                 down--;
//             }else {             // means no one is celebrity bcz someone has to know them(a celeb is known by everyone)
//                 top++;
//                 down--;
//             }
            
//         }
        
//         if(top>down) return -1;
        
//         for(int i=0; i<n; i++){
            
//             if(i==top) continue;
//             if(mat[top][i]==0 && mat[i][top]==1){           //knows no body but known by everybody 
//             }
//             else return -1;
            
//         }
        
        
//         return top;
       
//     }
// }
        
        
      



/*
NOTES & INTUITION (Stack elimination):
- Push everyone, then repeatedly pop two people A, B: if A knows B, A can't be the
  celeb -> push B back; else B can't be (A doesn't know B) -> push A back.
- Each round removes one person, so after n-1 rounds one candidate C is left.
- Must still verify C (knows nobody, known by everyone) -> else -1.
- Needs `import java.util.Stack;` (not imported in this file) if uncommented.
- Time: O(n), Space: O(n) for the stack.
*/
// Stack based approach        
        
      
// class Solution {
    
//     // Function to check if a knows b
//     private boolean knows(int[][] mat, int a, int b) {
//         return mat[a][b] == 1;
//     }
    
//     public int celebrity(int mat[][]) {
//         Stack<Integer> stack = new Stack<>();
        
//         int n=mat.length;
//         // Step 1: Push all people to the stack
//         for (int i = 0; i < n; i++) {
//             stack.push(i);
//         }

//         // Step 2: Find the potential celebrity
//         while (stack.size() > 1) {
//             int A = stack.pop();
//             int B = stack.pop();
            
//             if (knows(mat, A, B)) {
//                 // A knows B, so A cannot be a celebrity, push B
//                 stack.push(B);
//             } else {
//                 // A doesn't know B, so B cannot be a celebrity, push A
//                 stack.push(A);
//             }
//         }

//         // Step 3: Verify the potential celebrity
//         int C = stack.pop();

//         // C should not know anyone, and everyone should know C
//         for (int i = 0; i < n; i++) {
//             if (i != C && (knows(mat, C, i) || !knows(mat, i, C))) {
//                 return -1; // No celebrity found
//             }
//         }

//         // Step 4: Return the celebrity
//         return C;
//     }
// }

      
      
          

