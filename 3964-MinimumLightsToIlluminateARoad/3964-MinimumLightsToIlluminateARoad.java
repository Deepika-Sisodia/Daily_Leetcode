// Last updated: 12/28/2026, 3:11:19 PM
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];

        for(int i=0; i<n; i++){
            int v = lights[i];

            if(v>0){
                int start = Math.max(0,i-v);
                int end = Math.min(n-1,i+v);

                diff[start]++;
                diff[end+1]--;
            }
        }

        int cover = 0;
        boolean[] arr = new boolean[n];

        for(int i=0; i<n; i++){
            cover+=diff[i];
            arr[i] = cover>0;
        }

        int bulbs = 0;
        int i=0; 

        while(i<n){
            if(arr[i]){
                i++;
            }
            else{
                int pos = Math.min(i + 1, n - 1);

                bulbs++;

                int end = Math.min(n - 1, pos + 1);

                for (int j = i; j <= end; j++) {
                    arr[j] = true;
                }

                i = end + 1;
            }
        }

        return bulbs;
    }
}