// Last updated: 1/1/2027, 7:59:15 PM
class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();

        for(int i: nums){
            set.add(i);
        }

        int ans = 0;

        for(int i: set){
            if(!set.contains(i-1)){
                int curr = i;
                int l = 1;

                while(set.contains(curr+1)){
                    l++;
                    curr++;
                }

                ans = Math.max(l,ans);
            }
        }

        return ans;
        
    }
}