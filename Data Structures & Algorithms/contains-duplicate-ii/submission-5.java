class Solution {
    public boolean containsNearbyDuplicate(int[] numbers, int key) {
        int size = numbers.length;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] == numbers[j] && Math.abs(i - j) <= key) {
                    return true;
                }
            }
        }
        return false;
    }
}