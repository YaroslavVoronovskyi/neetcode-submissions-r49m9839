class Solution {
    public int findMin(int[] numbers) {
        int min = numbers[0];
        for (int index = 0; index < numbers.length; index++) {
            min = Math.min(min, numbers[index]);
        }
        return min;
    }
}
