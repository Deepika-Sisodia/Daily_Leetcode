// Last updated: 12/28/2026, 3:28:43 PM
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if(n%groupSize != 0) return false;

        Arrays.sort(hand);

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(hand[i], map.getOrDefault(hand[i],0)+1);
        }

        for(int i=0; i<n; i++){
           int start = hand[i];
           if(map.get(start)==0) continue;

            for(int j=0; j<groupSize; j++){
                int curr = start + j;
                if(!map.containsKey(curr) || map.get(curr)==0){
                    return false;
                }
                map.put(curr, map.get(curr)-1);
            }
        }

        return true;

    }
}