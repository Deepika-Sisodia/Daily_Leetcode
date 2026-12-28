// Last updated: 12/28/2026, 3:28:48 PM
class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        isVisited(rooms,0,visited);

        for(boolean b: visited){
            if(!b) return false;
        }
        return true;
    }

    public static void isVisited(List<List<Integer>> rooms, int idx, boolean[] visited){
        if(visited[idx]){
            return;
        }

        visited[idx] = true;
        for(int key: rooms.get(idx)){
            isVisited(rooms,key,visited);
        }
    }
}