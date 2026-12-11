class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int result = 0;
        int size = heights.length - 1;
        while (left <= right) {
            int minHeight = Math.min(heights[left], heights[right]);
            int width = size;
            // if (heights[left] > heights[right]) {
                // width = heights[left] - heights[right];
            // } else if (heights[left] < heights[right]) {
                // width = heights[right] - heights[left];
            // } else {
                // width = 1;
            // }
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
                // right--;
            }
            
        }
        return result;
    }
}
