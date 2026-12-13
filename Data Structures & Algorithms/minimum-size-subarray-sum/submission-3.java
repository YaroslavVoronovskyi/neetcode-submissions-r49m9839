class Solution {
    public int minSubArrayLen(int target, int[] numbers) {
        int size = numbers.length;
        int result = Integer.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            int sum = 0;
            int j = i;
            while (j < size) {
                sum += numbers[j];
                if (sum >= target) {
                    result = Math.min(result, j - i + 1);
                    break;
                }
                j++;
            } 
        }
        return result == Integer.MAX_VALUE ? 0 : result;
    }
}