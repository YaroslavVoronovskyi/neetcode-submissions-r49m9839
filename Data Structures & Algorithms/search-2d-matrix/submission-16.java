class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int[] array : matrix) {
            int left = 0;
            int right = array.length - 1;
            while (left <= right) {
                int middle = left + (right - left) / 2;
                if (array[middle] == target) {
                    return true;
                } else if (array[middle] < target) {
                    left = middle + 1;
                } else {
                    right = middle - 1;
                }
            }
        }
        return false;
    }
}
