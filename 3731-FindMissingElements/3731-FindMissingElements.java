// Last updated: 12/28/2026, 3:12:46 PM
class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        ArrayList<Integer> ll = new ArrayList<>();

        int start = nums[0];
        int i=1;

        while(i<n){
            if(start+1 != nums[i]){
                ll.add(start+1); 
            }
            else{
                i++;
            }
            start++;
        }

        return ll;
    }
}