class Solution {
    public void reverseString(char[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            char character = array[left];
            array[left] = array[right];
            array[right] = character;
            left++;
            right--;
        }
    }
}