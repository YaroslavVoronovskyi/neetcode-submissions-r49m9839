class Solution {
    public int findMin(int[] numbers) {
        int min = numbers[0];
        for (int number : numbers) {
            min = Math.min(min, number);
        }
        return min;
    }
}
