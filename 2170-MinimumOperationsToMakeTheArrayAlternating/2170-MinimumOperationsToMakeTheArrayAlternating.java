// Last updated: 12/28/2026, 3:18:13 PM
class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map1 = new HashMap<>();
        HashMap<Integer, Integer> map2 = new HashMap<>();

        for(int i=0; i<n; i++){
            if(i%2==0){
                map1.put(nums[i], map1.getOrDefault(nums[i],0)+1);
            }
            else{
                map2.put(nums[i], map2.getOrDefault(nums[i],0)+1);
            }
        }

        int[] even = getTopTwo(map1);
        int[] odd = getTopTwo(map2);
        if(even[0]!=odd[0]){
            return n-(even[1]+odd[1]);
        }

        int opt1 = n - (even[1]+odd[3]);
        int opt2 = n - (even[3]+odd[1]);

        return Math.min(opt1,opt2);
    }

    public int[] getTopTwo(HashMap<Integer, Integer> map){
        int maxVal = -1;
        int maxFreq = 0;
        int secondVal = -1;
        int secondFreq = 0;

        for(int key: map.keySet()){
            int freq = map.get(key);

            if(freq>maxFreq){
                secondFreq = maxFreq;
                secondVal = maxVal;

                maxFreq = freq;
                maxVal = key;
            }
            else if(freq>secondFreq){
                secondFreq = freq;
                secondVal = key;
            }
        }

        return new int[] {maxVal, maxFreq, secondVal, secondFreq};
    }
}