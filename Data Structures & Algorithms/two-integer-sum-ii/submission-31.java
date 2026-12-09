class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int current = numbers[left] + numbers[right];
            if (current == target) {
                return new int[]{left + 1, right + 1};
            } else if (current > target) {
                right--;
            } else if (current < target) {
                left++;
            }
        }
        return new int[0];
    }
}
