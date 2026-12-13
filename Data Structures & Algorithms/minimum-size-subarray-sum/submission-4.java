class Solution {
    public int minSubArrayLen(int target, int[] numbers) {
        int left = 0;
        int sum = 0;
        int result = Integer.MAX_VALUE;
        for (int right = 0; right < numbers.length; right++) {
            sum += numbers[right];
            while (sum >= target) {
                result = Math.min(right - left + 1, result);
                sum -= numbers[left];
                left++;
            } 
        }
        return result == Integer.MAX_VALUE ? 0 : result;
    }
}