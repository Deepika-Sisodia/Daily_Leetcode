// Last updated: 12/28/2026, 3:11:38 PM
class Solution {
    public int minOperations(int[] nums) {
        int max = 100000 + 10000;
        boolean[] isPrime = sieve(max);

        int ops = 0;
        
        for(int i=0; i<nums.length; i++){
            int val = nums[i];

            if(i % 2 == 0){
                while(!isPrime[val]){
                    val++;
                    ops++;
                }
            }
            else{
                while(isPrime[val]){
                    val++;
                    ops++;
                }
            }
        }

        return ops;
    }

    public boolean[] sieve(int n){
        boolean[] isPrime = new boolean[n+1];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        for(int i=2; i*i<=n; i++){
            if(isPrime[i]){
                for(int j=i*i; j<=n; j+=i){
                    isPrime[j] = false;
                }
            }
        }

        return isPrime;
    }
}