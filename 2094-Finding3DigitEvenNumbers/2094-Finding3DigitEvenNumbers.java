// Last updated: 12/28/2026, 3:18:38 PM
class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int n = digits.length;
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                for(int k=0; k<n; k++){
                    if(i!=j && j!=k && i!=k){
                        if(digits[i] != 0 && digits[k] % 2 == 0){
                            int num = digits[i]*100 + digits[j]*10 + digits[k];
                            set.add(num);
                        }
                    }
                }
            }
        }

        int[] ans = new int[set.size()];
        int idx = 0;

        for(int num : set) {
            ans[idx++] = num;
        }

        Arrays.sort(ans);

        return ans;
    }
}