// Last updated: 12/28/2026, 3:21:47 PM
class Solution {
    public int minInsertions(String s) {
        int insertions = 0;
        int openNeeded = 0; // count of '(' that need matching
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (ch == '(') {
                openNeeded++;
            } else { // ch == ')'
                // Check if next char is also ')'
                if (i + 1 < s.length() && s.charAt(i + 1) == ')') {
                    i++; // consume the second ')'
                    if (openNeeded > 0) {
                        openNeeded--; // matched with one '('
                    } else {
                        insertions++; // need to insert one '('
                    }
                } else {
                    // single ')' encountered
                    if (openNeeded > 0) {
                        openNeeded--;      // match with one '('
                        insertions++;      // need one more ')' 
                    } else {
                        insertions += 2;   // need '(' and ')'
                    }
                }
            }
        }
        
        // Each unmatched '(' needs 2 ')'
        return insertions + openNeeded * 2;
    }
}