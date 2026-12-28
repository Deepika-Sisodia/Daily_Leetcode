// Last updated: 12/28/2026, 3:31:28 PM
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] arr = new int[26];

        for(int i=0; i<tasks.length; i++){
            arr[tasks[i]-'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i: arr){
            if(i>0) pq.offer(i);
        }

        int time = 0;
        while(!pq.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            int cycle = n+1;
            int k = 0;
            while(!pq.isEmpty() && k<cycle){
                int curr = pq.poll();
                curr--;

                if(curr>0){
                    temp.add(curr);
                }

                k++;
            }

            for(int i: temp){
                pq.add(i);
            }

            if(pq.size()>0){
                time += cycle;
            }
            else{
                time += k;
            }
        }

        return time;
    }
}