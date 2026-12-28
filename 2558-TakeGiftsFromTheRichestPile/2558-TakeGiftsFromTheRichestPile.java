// Last updated: 12/28/2026, 3:16:35 PM
class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i : gifts){
            pq.add(i);
        }

        while(k>0 && !pq.isEmpty()){
            int a = pq.poll();
            a = (int) Math.sqrt(a);
            pq.add(a);
            k--;
        }

        long sum = 0;
        while(!pq.isEmpty()){
            sum += pq.poll();
        }

        return sum;

    }
}