// Last updated: 1/1/2027, 7:56:16 PM
class Solution {
    ArrayList<String> ll =  new ArrayList<>();
    public List<String> findWords(char[][] board, String[] words) {
        Trie t = new Trie();
        for (String s : words) {
            t.insert(s);
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (t.root.child.containsKey(board[i][j])) {
                    t.search(board, i, j, t.root,ll);
                }
            }
        }

        return ll;
    }

    static class Trie {
        class Node {
            char ch;
            String isTerminal;
            HashMap<Character, Node> child;

            Node(char ch) {
                this.ch = ch;
                child = new HashMap<>();
            }
        }

        Node root;

        public Trie() {
            root = new Node('*');
        }

        public void insert(String word) {
            Node curr = root;
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (!curr.child.containsKey(ch)) {
                    curr.child.put(ch, new Node(ch));
                }
                curr = curr.child.get(ch);
            }
            curr.isTerminal = word;
        }

        public void search(char[][] maze, int i, int j, Node node,ArrayList<String> ll) {

            if (i < 0 || j < 0 || i >= maze.length || j >= maze[0].length
                    || maze[i][j] == '*'
                    || !node.child.containsKey(maze[i][j])) {
                return;
            }

            char ch = maze[i][j];
            node = node.child.get(ch);

            if (node.isTerminal != null) {
                ll.add(node.isTerminal);
                node.isTerminal = null; // avoid duplicates
            }

            maze[i][j] = '*';

            search(maze, i + 1, j, node,ll);
            search(maze, i - 1, j, node,ll);
            search(maze, i, j + 1, node,ll);
            search(maze, i, j - 1, node,ll);

            maze[i][j] = ch;
        }
    }
}