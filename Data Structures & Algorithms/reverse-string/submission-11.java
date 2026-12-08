class Solution {
    public void reverseString(char[] array) {
        Stack<Character> stack = new Stack<>();
        for (char character : array) {
            stack.add(character);
        }

        int index = 0;
        while (!stack.isEmpty()) {
            array[index] = stack.pop();
            index++;
        }
    }
}