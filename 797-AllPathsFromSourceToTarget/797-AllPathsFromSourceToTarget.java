// Last updated: 12/28/2026, 3:29:11 PM
class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        paths(graph,0,path,result);
        return result;
    }

    public void paths(int[][] graph, int idx,List<Integer> path, List<List<Integer>> result){
        path.add(idx);

        if(idx==graph.length-1){
            result.add(new ArrayList<>(path));
        }
        
        for(int i: graph[idx]){
            paths(graph,i,path,result);
        }

        path.remove(path.size()-1);
    }
}