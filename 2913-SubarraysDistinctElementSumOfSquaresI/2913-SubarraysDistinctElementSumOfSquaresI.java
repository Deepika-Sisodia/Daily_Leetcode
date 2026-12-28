// Last updated: 12/28/2026, 3:15:45 PM
class Solution {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        long sum = 0;
        int mod = 1_000_000_007;

        for (int i = 0; i < n; i++) {
            Set<Integer> set = new HashSet<>();
            long distinct = 0;

            for (int j = i; j < n; j++) {
                if (set.add(nums.get(j))) {
                    distinct++;
                }

                sum = (sum + distinct * distinct) % mod;
            }
        }

        return (int) sum;
    }
}