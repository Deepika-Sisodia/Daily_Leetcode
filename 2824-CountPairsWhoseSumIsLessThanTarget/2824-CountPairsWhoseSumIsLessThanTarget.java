// Last updated: 12/28/2026, 3:16:06 PM
class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int count = 0;
        int i=0;
        int j=nums.size()-1;
        while(i<j){
            int sum=nums.get(i)+nums.get(j);
            if(sum<target){
                count=count+(j-i);
                i++;
            }
            else{
                j--;
            }
        }
        return count;
        
    }
}