// Last updated: 12/28/2026, 3:23:34 PM
class Solution {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        boolean[] visited = new boolean[n];

        return func(arr,start,visited);
    }

    public boolean func(int[] arr, int idx, boolean[] visited){
        if(idx<0 || idx>=arr.length || visited[idx]){
            return false;
        }

        if(arr[idx]==0){
            return true;
        }

        visited[idx] = true;

        boolean a = func(arr,idx+arr[idx],visited);
        boolean b = func(arr,idx-arr[idx],visited);

        return a || b;
    }
}