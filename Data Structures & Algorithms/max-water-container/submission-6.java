class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int result = 0;
        int width = heights.length - 1;
        while (left <= right) {
            int minHeight = Math.min(heights[left], heights[right]);
            int score = minHeight * width;
            result = Math.max(score, result);
            if (heights[left] < heights[right]) {
                left++;
                width--;
            } else if (heights[left] > heights[right]) {
                right--;
                width--;
            } else {
                left++;
                width--;
            }
        }
        return result;
    }
}
