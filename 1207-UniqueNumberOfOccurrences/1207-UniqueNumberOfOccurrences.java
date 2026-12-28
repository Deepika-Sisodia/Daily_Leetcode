// Last updated: 12/28/2026, 3:24:38 PM
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }

        Set<Integer> set = new HashSet<>();

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            int val = entry.getValue();

            if(set.contains(val)){
                return false;
            }

            set.add(val);
        }

        return true;
    }
}