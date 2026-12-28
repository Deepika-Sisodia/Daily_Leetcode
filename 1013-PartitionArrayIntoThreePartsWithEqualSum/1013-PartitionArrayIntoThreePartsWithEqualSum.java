// Last updated: 12/28/2026, 3:26:12 PM
class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int n = arr.length;

        int sum = 0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }

        if(sum % 3 != 0) return false;

        sum = sum / 3;
        int count = 0;
        int curr = 0;
        for(int i=0; i<n; i++){
            curr += arr[i];
            if(curr==sum){
                count++;
                curr = 0;
            }
        }

        return count >= 3;
    }
}