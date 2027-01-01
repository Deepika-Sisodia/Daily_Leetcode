// Last updated: 1/1/2027, 7:56:18 PM
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] arr: prerequisites){
            int u = arr[0];
            int v = arr[1];
            adj.get(v).add(u);
        }
        int[] res = new int[numCourses];
        Queue<Integer> q = new LinkedList<>();
        int[] indegree = new int[numCourses];
        int courses = 0;
        for(int u=0; u<numCourses; u++){
            for(int v: adj.get(u)){
                indegree[v]++;
            }
        }

        for(int i=0; i<indegree.length; i++){
            if(indegree[i]==0){
                q.add(i);
                courses++;
            }
        }
        int k=0;
        while(!q.isEmpty()){
            int t = q.remove();
            res[k] = t;
            k++;
            for(int i: adj.get(t)){
                indegree[i]--;
                if(indegree[i]==0){
                    q.add(i);
                    courses++;
                }
            }
        }
        if(courses!=numCourses) return new int[] {};
        return res;   
    }
}