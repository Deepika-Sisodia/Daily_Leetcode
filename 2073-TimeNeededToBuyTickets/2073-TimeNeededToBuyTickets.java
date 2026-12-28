// Last updated: 12/28/2026, 3:18:59 PM
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int t = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<tickets.length; i++){
            q.add(new int[] {i,tickets[i]});
        }

        while(!q.isEmpty()){
            t++;
            int[] curr = q.remove();
            curr[1]--;

            if(curr[1]==0){
                if(curr[0]==k){
                    return t;
                }
            }
            else{
                q.add(curr);
            }
        }

        return t;
    }
}