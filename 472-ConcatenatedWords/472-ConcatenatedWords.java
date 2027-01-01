// Last updated: 1/1/2027, 7:50:54 PM
class Solution {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Set<String> set = new HashSet<>(Arrays.asList(words));
        List<String> res = new ArrayList<>();

        for(int i=0; i<words.length; i++){
            set.remove(words[i]);

            Map<String, Boolean> map = new HashMap<>();

            if(isConcatenated(words[i],set,map)){
                res.add(words[i]);
            }
            set.add(words[i]);
        }

        return res;
    }

    public boolean isConcatenated(String word, Set<String> set, Map<String, Boolean> map){
        if(word.length()==0){
            return false;
        }

        if(map.containsKey(word)){
            return map.get(word);
        }

        for(int i=1; i<word.length(); i++){
            String prefix = word.substring(0,i);
            String suffix = word.substring(i);

            if(set.contains(prefix)){
                if(set.contains(suffix) || isConcatenated(suffix,set,map)){
                    map.put(word,true);
                    return true;
                }
            }
        }

        map.put(word,false);
        return false;
    }
}