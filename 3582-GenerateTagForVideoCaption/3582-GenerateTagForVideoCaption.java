// Last updated: 12/28/2026, 3:13:34 PM
class Solution {
    public String generateTag(String caption) {
        String[] arr = caption.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        sb.append('#');

        String first = arr[0].replaceAll("[^a-zA-Z]","").toLowerCase();
        sb.append(first);

        for(int i=1; i<arr.length; i++){
            String word = arr[i].replaceAll("[^a-zA-Z]","");
            if(word.isEmpty()) continue;

            char ch = Character.toUpperCase(word.charAt(0));

            sb.append(ch);
            sb.append(word.substring(1).toLowerCase());

            if(sb.length()>=100) break;
        }

        return sb.length() > 100 ? sb.substring(0, 100) : sb.toString();
    }
}