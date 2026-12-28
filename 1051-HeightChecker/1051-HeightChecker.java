// Last updated: 12/28/2026, 3:25:46 PM
class Solution {
    public int heightChecker(int[] heights) {
        int[] arr = new int[heights.length];
        for(int i=0; i<heights.length; i++){
            arr[i]=heights[i];
        }
        Arrays.sort(arr);
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(heights[i]!=arr[i]){
                count++;
            }

        }
        return count;
        
    }
}