class Solution {
    public boolean isPalindrome(String expression) {
        StringBuilder builder = new StringBuilder();
        for (char character : expression.toCharArray()) {
            if (Character.isLetterOrDigit(character)) {
                builder.append(Character.toLowerCase(character));
            }
        }
        return builder.toString().equals(builder.reverse().toString());
    }
}
