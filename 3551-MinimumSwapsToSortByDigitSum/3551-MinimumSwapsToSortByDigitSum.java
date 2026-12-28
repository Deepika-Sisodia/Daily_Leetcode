// Last updated: 12/28/2026, 3:13:56 PM
class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[][] arr = new int[n][3];

        for(int i=0; i<n; i++){
            int a = nums[i];
            int s = 0;

            while(a>0){
                int rem = a%10;
                s += rem;
                a /= 10;
            }

            arr[i][0] = nums[i];
            arr[i][1] = s;
            arr[i][2] = i;
        }

        Arrays.sort(arr, (a,b)->{
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int swaps = 0;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i] || arr[i][2] == i) {
                continue;
            }

            int cycleSize = 0;
            int j = i;

            while (!visited[j]) {
                visited[j] = true;
                j = arr[j][2];
                cycleSize++;
            }

            if (cycleSize > 1) {
                swaps += cycleSize - 1;
            }
        }

        return swaps;
    }
}