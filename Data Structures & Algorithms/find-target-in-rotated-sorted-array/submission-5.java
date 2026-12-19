class Solution {
    public int search(int[] numbers, int target) {
        int result = -1;
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] == target) {
                result = index;
            }
         }
        return result;
    }
}
