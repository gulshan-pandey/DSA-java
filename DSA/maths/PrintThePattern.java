package DSA.maths;

public class PrintThePattern {
    /**
     * You are given a number n. You need to print the pattern for the given value of n.

        For n = 2 the pattern will be 
        2 2 1 1
        2 1

        For n = 3 the pattern will be 
        3 3 3 2 2 2 1 1 1
        3 3 2 2 1 1
        3 2 1

        Note: Instead of printing a new line print a "$" without quotes. After printing the total output, end of the line("$") is expected.
     * 
     */
}


/*
NOTES & INTUITION (3 nested loops):
- Outer loop i = n..1 -> one output "line" per i; each line ends with "$".
- Middle loop j = n..1 -> the numbers printed in decreasing order.
- Inner loop k = 1..i -> each number j is repeated i times on line i.
  e.g. n=2: i=2 -> "2 2 1 1 $", i=1 -> "2 1 $".
- Gotcha: a space is printed after every number (also before "$"); GfG accepts it.
- Time: O(n^3) (total prints = n * (1+2+..+n)), Space: O(1).
*/
class GfG {
    void printPat(int n) {
        // Your code here
       for (int i = n; i > 0; i--) {
            for (int j = n; j > 0; j--) {
                for (int k = 1; k <= i; k++) {
                    System.out.print(j +" ");
                    
                }
            }
            System.out.print("$");
        }
    }
}
