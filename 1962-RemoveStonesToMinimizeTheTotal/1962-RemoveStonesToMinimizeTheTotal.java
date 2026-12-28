// Last updated: 12/28/2026, 3:19:25 PM
class Solution {
    public int minStoneSum(int[] piles, int k) {
        int n = piles.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i=0; i<n; i++){
            pq.add(piles[i]);
        }

        while(k-->0){
            int curr = pq.poll();
            int val = (int) Math.ceil((double) curr / (double) 2);

            pq.add(val);
        }
        int sum = 0;
        while(!pq.isEmpty()){
            int curr = pq.poll();
            sum += curr;
        }

        return sum;
    }
}