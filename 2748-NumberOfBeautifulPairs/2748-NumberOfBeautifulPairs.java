// Last updated: 12/28/2026, 3:16:17 PM
class Solution {
    public int countBeautifulPairs(int[] nums) {
        int c=0;
        for(int i=0; i<nums.length; i++){
            int first = firstDigit(nums[i]);
            for(int j=i+1; j<nums.length; j++){
                int second = nums[j]%10;
                if(areCoprimes(first,second)){
                    c++;
                }
            }
        }

        return c;
    }

    public static boolean areCoprimes(int a, int b){
        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a==1;
    }

    public static int firstDigit(int n){
        while(n>=10){
            n=n/10;
        }
        return n;
    }
}