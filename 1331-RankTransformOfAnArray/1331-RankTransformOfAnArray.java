// Last updated: 12/28/2026, 3:24:56 PM
class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        List<Integer> ll = new ArrayList<>();

        Map<Integer, Integer> map = new HashMap<>();

        for(int i : arr){
            ll.add(i);
        }

        Collections.sort(ll);

        int rank = 1;

        for(int i=0; i<n; i++){
            if(!map.containsKey(ll.get(i))){
                map.put(ll.get(i), rank);
                rank++;
            }
        }

        for(int i=0; i<n; i++){
            arr[i] = map.get(arr[i]);
        }

        return arr;
    }
}