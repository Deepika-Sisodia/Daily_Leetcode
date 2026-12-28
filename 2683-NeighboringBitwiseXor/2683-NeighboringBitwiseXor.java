// Last updated: 12/28/2026, 3:16:21 PM
class Solution {
    public boolean doesValidArrayExist(int[] derived) {
        return doesValid(derived);
    }
    public static boolean doesValid(int[] arr){
        int xor = 0;
        for(int v: arr){
            xor ^= v;
        }

        return xor==0;
    }
}