// Last updated: 12/28/2026, 3:24:00 PM
class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for(int i=0; i<nums1.length; i++){
            set1.add(nums1[i]);
        }

        for(int i=0; i<nums2.length; i++){
            set2.add(nums2[i]);
        }

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();

        for(int i: set1){
            if(!set2.contains(i)){
                l1.add(i);
            }
        }

        for(int i: set2){
            if(!set1.contains(i)){
                l2.add(i);
            }
        }

        ans.add(l1);
        ans.add(l2);

        return ans;
    }
}