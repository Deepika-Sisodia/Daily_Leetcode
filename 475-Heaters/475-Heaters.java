// Last updated: 1/1/2027, 7:50:44 PM
class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int lo = 0;
        int hi = Math.max(houses[houses.length-1], heaters[heaters.length-1]);
        int ans = hi;

        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(isPossible(houses,heaters,mid)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] houses, int[] heaters, int rad){
        int i=0, j=0;

        while(i<houses.length && j<heaters.length){
            if(houses[i]>=heaters[j]-rad && houses[i]<=heaters[j]+rad){
                i++;
            }
            else if(houses[i]<heaters[j]-rad){
                return false;
            }
            else if(houses[i]>heaters[j]+rad){
                j++;
            }
        }

        if(i==houses.length){
            return true;
        }

        return false;
    }
}