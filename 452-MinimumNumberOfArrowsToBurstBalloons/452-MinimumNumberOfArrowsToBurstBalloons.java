// Last updated: 1/1/2027, 7:51:08 PM
class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)-> Integer.compare(a[1],b[1]));
        int arrow = 1;
        int pos = points[0][1];
        for(int i=1; i<points.length; i++){
            if(points[i][0] > pos){
                arrow++;
                pos = points[i][1];
            }
        }
        return arrow;
    }
}