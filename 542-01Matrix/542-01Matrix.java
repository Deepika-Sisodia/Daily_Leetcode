// Last updated: 12/28/2026, 3:32:32 PM
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int[][] res = new int[mat.length][mat[0].length];
        for(int[] i: res){
            Arrays.fill(i,-1);
        }
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                if(mat[i][j]==0){
                    res[i][j]=0;
                    q.offer(new int[] {i,j});
                }
            }
        }
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int[] d: dir){
                int newR = r+d[0];
                int newC = c+d[1];
                if(newR>=0 && newC>=0 && newR<mat.length && newC<mat[0].length && res[newR][newC]==-1){
                    res[newR][newC] = res[r][c]+1;
                    q.offer(new int[] {newR,newC});
                }
            }
        }
        return res;
    }
}