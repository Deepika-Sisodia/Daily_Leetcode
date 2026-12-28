// Last updated: 12/28/2026, 3:27:13 PM
class Solution {
    public String largestTimeFromDigits(int[] arr) {
        
        int[] count = new int[10];
        for(int i: arr){
            count[i]++;
        }

        for(int i=23; i>=0; i--){
            for(int j=59; j>=0; j--){
                int[] temp = new int[10];

                temp[i/10]++;
                temp[i%10]++;
                temp[j/10]++;
                temp[j%10]++;

                if(matches(count,temp)){
                    return String.format("%02d:%02d", i, j);
                }
            }
        }

        return "";
    }

    public static boolean matches(int[] count, int[] temp){
        for(int i=0; i<10; i++){
            if(count[i]!=temp[i]){
                return false;
            }
        }

        return true;
    }
}