class Solution {
    public int removeDuplicates(int[] numbers) {
        int left = 1;
        for (int right = 1; right < numbers.length; right++) {
            if (numbers[right] != numbers[right - 1]) {
                numbers[left] = numbers[right];
                left++;
            }
        }
        return left;
    }
}