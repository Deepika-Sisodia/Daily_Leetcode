// Last updated: 12/28/2026, 3:13:50 PM
class Solution {
    public int maxProduct(int n) {
        List<Integer> ll = new ArrayList<>();

        while(n>0){
            ll.add(n%10);
            n/=10;
        }

        Collections.sort(ll);

        if(ll.size()==1) return ll.get(0);

        return ll.get(ll.size()-1)*ll.get(ll.size()-2);
    }
}