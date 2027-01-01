// Last updated: 1/1/2027, 7:53:04 PM
class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp,1);

        int[] idx = new int[n];
        int max = 1;
        int last = 0;

        for(int i=1; i<n; i++){
            idx[i] = i;
            for(int j=0; j<i; j++){
                if(nums[i]%nums[j]==0 && 1 + dp[j] > dp[i]){
                    dp[i] = 1 + dp[j];
                    idx[i] = j;
                }

            }

            if(dp[i]>max){
                max = dp[i];
                last = i;
            }
        }

        List<Integer> ans = new ArrayList<>();

        int i = last;

        while(i != idx[i]){
            ans.add(nums[i]);
            i = idx[i];
        }

        ans.add(nums[i]);

        return ans;

    }
}