// Last updated: 12/28/2026, 3:32:44 PM
class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);

        int sum = 0;
        int max = 0;
        for(int i=0; i<n; i++){
            if(nums[i]==0){
                sum += -1;
            }
            else{
                sum += 1;
            }

            if(map.containsKey(sum)){
                int len = i - map.get(sum);
                max = Math.max(max,len);
            }
            else{
                map.put(sum,i);
            }
        }

        return max;
    }
}