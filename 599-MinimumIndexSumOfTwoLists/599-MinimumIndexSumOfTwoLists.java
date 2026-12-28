// Last updated: 12/28/2026, 3:31:35 PM
class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String, Integer> map = new HashMap<>();

        for(int i=0; i<list1.length; i++){
            map.put(list1[i], i);
        }

        List<String> ans = new ArrayList<>();
        int min = Integer.MAX_VALUE;

        for(int i=0; i<list2.length; i++){
            String s = list2[i];
            if(map.containsKey(s)){
                int sum = map.get(s) + i;
                if(sum < min){
                    min = sum;

                    ans.clear();
                    ans.add(s);
                }
                else if(sum == min){
                    ans.add(s);
                }
            }
        }

        return ans.toArray(new String[0]);
    }
}