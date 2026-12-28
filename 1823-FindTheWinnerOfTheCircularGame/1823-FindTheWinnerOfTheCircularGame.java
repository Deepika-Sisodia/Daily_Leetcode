// Last updated: 12/28/2026, 3:20:04 PM
class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=1; i<=n; i++){
            q.add(i);
        }

        while(q.size()>1){
            for(int i=1; i<k; i++){
                int r = q.poll();
                q.add(r);
            }
            q.poll();
        }

        return q.peek();
    }
}