// Last updated: 12/28/2026, 3:20:40 PM
class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int units = 0;
        Arrays.sort(boxTypes,(a,b)-> b[1]-a[1]);
        for(int i=0; i<boxTypes.length; i++){
            if(truckSize>=boxTypes[i][0]){
                units = units + (boxTypes[i][0]*boxTypes[i][1]);
                truckSize -= boxTypes[i][0];
            }
            else{
                units = units + (truckSize)*boxTypes[i][1];
                break;
            }
        }
        return units;
    }
}