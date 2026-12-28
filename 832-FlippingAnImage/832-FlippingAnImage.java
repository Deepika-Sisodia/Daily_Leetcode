// Last updated: 12/28/2026, 3:28:53 PM
class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0; i<image.length; i++){
            int[] arr = image[i];
            int j=0, k=arr.length-1;
            while(j<=k){
                int temp = arr[j];
                arr[j] = arr[k]^1;
                arr[k] = temp^1;
                j++;
                k--;

            }
            // int n = 0;
            // while(n<arr.length){
            //     if(arr[n]==0){
            //         arr[n]=1;
            //     }
            //     else{
            //         arr[n]=0;
            //     }
            //     n++;
            // }
        }
        return image;
    }
}