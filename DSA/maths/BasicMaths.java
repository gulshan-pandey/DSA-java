package DSA.maths;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BasicMaths {

    
    ///////////////////////gcd//////////////////////////////////
    /*
    NOTES & INTUITION (GCD brute force):
    - GCD (greatest common divisor) can't be bigger than min(a,b), so count down
      from min(a,b) and stop at the first number dividing both.
    - Caveat: if a or b is 0, min = 0 -> loop never runs and returns 0
      (mathematically gcd(a, 0) = a).
    - Time: O(min(a,b)), Space: O(1).
    */
    public static int gcd(int a, int b){       // greatest common dinominator
        int res = Math.min(a,b);
        while(res>0){
            if(a%res==0 && b%res==0){
                break;
            }
            res--;
        }
        return res;
    }


    //{ optimized solution }
    /*
    NOTES & INTUITION (Euclidean algorithm):
    - gcd(a, b) = gcd(b, a % b), base case gcd(a, 0) = a. Any common divisor of a and b
      also divides a % b, so the answer never changes while numbers shrink fast.
    - If a < b the first call just swaps them (a % b = a).
    - Caveat: the recursive call is `gcd(b,a%b)`, which calls the OUTER brute-force gcd,
      not efficientgcd -> only one Euclid step actually happens.
    - Time (true Euclid): O(log(min(a,b))), Space: O(log) recursion stack.
    */
class Solution {
    public static int efficientgcd(int a, int b) {
        // code here
        if(b==0) return a;
        else return gcd(b,a%b);     // if b is> a then it will just reverse the numbers          example   gcd(12,15) -> gcd(15,12) -> gcd(12,3) -> gcd(3,0) -> 3      example2  gcd(10,15) -> gcd(15,10) -> gcd(10 ,5) -> gcd(5,0) -> 5

    }
}
        

/////////////////////////////LCM///////////////////////////////
    /*
    NOTES & INTUITION (LCM brute force):
    - LCM is at least max(a,b); keep incrementing until divisible by both.
    - Better formula: lcm(a,b) = a / gcd(a,b) * b (divide first to avoid overflow).
    - Time: O(a*b) worst case, Space: O(1). Breaks (division by zero) if a or b is 0.
    */
    public static int lcm(int a, int b){       // least common multiple
        int res = Math.max(a,b);
        while(res%a!=0 || res%b!=0){
            res++;
        }
        return res;
    }




    /////////////PRIME CHECK////////////////////////
    /*
    NOTES & INTUITION (Prime check by trial division up to sqrt(n)):
    - If n = x * y then one of x, y is <= sqrt(n), so checking divisors 2..sqrt(n) is enough.
    - Caveat: n = 0 or 1 returns true (loop doesn't run) but they are NOT prime;
      add `if (n < 2) return false;`.
    - `i*i <= n` avoids calling Math.sqrt every iteration.
    - Time: O(sqrt(n)), Space: O(1).
    */
    public static boolean isPrime(int n){
        for(int i=2;i<=Math.sqrt(n);i++){      // or   for( int i=2 ; i*i<= N ; i++)
            if(n%i==0){
                return false;
            }
        }
        return true;
    }




    //////////////////count the number of primes using sieve of eranthosnes///////////
    /*
    NOTES & INTUITION (Sieve of Eratosthenes, counts primes STRICTLY less than n):
    - Assume all 2..n-1 are prime, then for each prime i cross out its multiples.
    - Outer loop only till i*i < n: any composite < n has a factor <= sqrt(n).
    - Inner loop starts at i*i because smaller multiples (2i, 3i, ...) were already
      crossed out by smaller primes. Skip i if it is already crossed out.
    - Time: O(n log log n), Space: O(n).
    */
    public int countPrimes(int n) {
        boolean[] isPrime = new boolean[n];   // initialize n lenth array and all value to be true
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }
        
        for (int i = 2; i * i < n; i++) {     //2 to sqrt(n) loop
            if (!isPrime[i]) {
                continue;       // if the value is already false, then continue
            }
            for (int j = i * i; j < n; j += i) {     //  note here j = i * i cuz it will convert index into false starting from the square of that number because the numbers less than them have already turned itno false by the previous numbers
                isPrime[j] = false;
            }
        }

        int count = 0; 
        for (int i = 2; i < n; i++) {         // count the number of true
            if (isPrime[i]) {
                count++;
            }
        }
        
        return count; 
    }
    
    

    //////////////    number of divisors//////////////
    /*
    NOTES & INTUITION (All divisors in O(sqrt n)):
    - Divisors come in pairs (i, n/i); one of each pair is <= sqrt(n), so loop i*i <= n
      and add both i and n/i.
    - `(n/i) != i` avoids adding the square root twice (e.g. 6 for 36).
    - The list.contains checks are not needed (pairs never repeat) and cost O(d) each.
    - Prints the sorted divisors (not just the count) despite the heading.
    - Time: O(sqrt(n) + d log d) for sort, Space: O(d), d = number of divisors.
    */
    public static void divisor(int n){
        List<Integer> list = new ArrayList<Integer>();
     for(int i =1;i*i<=n;i++){
        if(n%i==0){
           if(!list.contains(i)){
              list.add(i);
  
           }
           if((n/i)!=i){
              if(!list.contains(n/i)){
                 list.add(n/i);
     
              }
           }
           
           }
           }
           Collections.sort(list);
           System.out.println(list);
        }


        

        // wap to swap two numbers without using 3rd variable
        /*
        NOTES & INTUITION (swap without temp, using + and -):
        - a = a+b (sum), b = sum-b = old a, a = sum-new b = old b.
        - XOR version also works: a ^= b; b ^= a; a ^= b.
        - Caveat: Java is pass-by-value, so this only swaps the local copies
          (that's why it prints inside); the caller's variables don't change.
        - Time: O(1), Space: O(1).
        */
        public static void swap(int a, int b){
            a=a+b;
            b=a-b;
            a=a-b;

            System.out.println(a + " " + b);
        }





    public static void main(String[] args) {
          System.out.println(gcd(8,6));
          System.out.println(Solution.efficientgcd(8,6));


          System.out.println("\n\n\n");
          int n = 30;



// demonstration of the sieve of erathosthenes
        // for (int i = 2; i < n; i++) {
        // System.out.println("i = " + i);
        // for (int j = i * i; j < n; j += i) {
        // System.out.println("  j = " + j);
        //     }
        // }

        divisor(28);


    }
}