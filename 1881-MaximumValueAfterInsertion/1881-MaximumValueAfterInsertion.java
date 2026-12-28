// Last updated: 12/28/2026, 3:19:51 PM
class Solution {
    public String maxValue(String n, int x) {
        StringBuilder sb = new StringBuilder();
        boolean inserted = false;
        for(int i=0; i<n.length(); i++){
            if(n.charAt(0)=='-'){
                if(i!=0 && n.charAt(i)-'0'> x && !inserted){
                    sb.append(x);
                    inserted = true;
                }
            }
            else{
                if(n.charAt(i)-'0'< x && !inserted){
                    sb.append(x);
                    inserted = true;
                }
            }
            sb.append(n.charAt(i));
        }
        
        if(!inserted){
            sb.append(x);
        }
        return sb.toString();
    }
}