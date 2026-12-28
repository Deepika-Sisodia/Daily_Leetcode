// Last updated: 12/28/2026, 3:12:30 PM
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        boolean[] arr = new boolean[101];
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            int val = bulbs.get(i);
            if(arr[val]==true){
                arr[val] = false;
            }
            else{
                arr[val] = true;
            }
        }

        for(int i=0; i<101; i++){
            if(arr[i]){
                ans.add(i);
            }
        }

        return ans;
    }
}