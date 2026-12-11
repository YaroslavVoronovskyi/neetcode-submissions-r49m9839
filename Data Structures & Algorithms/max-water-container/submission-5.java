class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int result = 0;
        int size = heights.length - 1;
        while (left <= right) {
            int minHeight = Math.min(heights[left], heights[right]);
            int width = size;
            int score = minHeight * width;
            result = Math.max(score, result);
            if (heights[left] < heights[right]) {
                left++;
                size--;
            } else if (heights[left] > heights[right]) {
                right--;
                size--;
            } else {
                left++;
                size--;
            }
        }
        return result;
    }
}
