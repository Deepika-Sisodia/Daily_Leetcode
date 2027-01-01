// Last updated: 1/1/2027, 7:59:18 PM
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord)) return 0;

        Set<String> set = new HashSet<>();
        for(int i=0; i<wordList.size(); i++){
            set.add(wordList.get(i));
        }

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord,1));

        while(!q.isEmpty()){
            Pair curr = q.poll();
            String currWord = curr.word;
            int steps = curr.level;

            if(currWord.equals(endWord)) return steps;

            for(int i=0; i<currWord.length(); i++){
                for(char ch='a'; ch<='z'; ch++){
                    char[] arr = currWord.toCharArray();
                    arr[i] = ch;
                    String replaced = new String(arr);
                    if(set.contains(replaced)){
                        set.remove(replaced);
                        q.add(new Pair(replaced,steps+1));
                    }
                }
            }

        }
        return 0;
    }

    class Pair{
        String word;
        int level;
        Pair(String word, int level){
            this.word = word;
            this.level = level;
        }
    }
}