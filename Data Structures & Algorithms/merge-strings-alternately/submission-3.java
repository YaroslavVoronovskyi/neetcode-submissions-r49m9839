class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder builder = new StringBuilder();
        int i = 0;
        int j = 0;
        while (i < word1.length() && j < word2.length()) {
            builder.append(word1.charAt(i)).append(word2.charAt(j));
            i++;
            j++;
        }
        builder.append(word1.substring(i));
        builder.append(word2.substring(j));
        return builder.toString();
    }
}