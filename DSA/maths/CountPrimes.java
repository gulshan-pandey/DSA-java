package DSA.maths;

public class CountPrimes {
    
}






/*
NOTES & INTUITION (Sieve of Eratosthenes):
- Count primes strictly LESS than n.
- Mark everything from 2 as prime, then for each prime i cross out its
  multiples. Start at i*i because smaller multiples (2i, 3i, ...) were already
  crossed out by smaller primes.
- Outer loop only needs i*i < n: any composite < n has a factor <= sqrt(n).
- Edge: n <= 2 -> 0 (loops do nothing; new boolean[0] or [1] is fine).
- Time: O(n log log n), Space: O(n).
*/
class Solution {        //sieve of erathosenes
    public int countPrimes(int n) {  
        boolean[] isPrime = new boolean[n];  
        for (int i = 2; i < n; i++) {  
            isPrime[i] = true;  
        }  
    
        for (int i = 2; i * i < n; i++) {  
            if (!isPrime[i]) {  
                continue;  
            }  
            for (int j = i * i; j < n; j += i) { // Start from i * i instead of i  
                isPrime[j] = false;  
            }  
        }  
    
        int count = 0;  
        for (int i = 2; i < n; i++) {  
            if (isPrime[i]) {  
                count++;  
            }  
        }  
    
        return count;  
    }  
}