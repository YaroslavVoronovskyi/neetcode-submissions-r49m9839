class Solution {
    public boolean containsNearbyDuplicate(int[] numbers, int key) {
        Set<Integer> set = new HashSet<>();
        int left = 0;
        for (int right = 0; right < numbers.length; right++) {
            if (right - left > key) {
                set.remove(numbers[left]);
                left++;
            }
            if (set.contains(numbers[right])) {
                return true;
            }
            set.add(numbers[right]);
        }
        return false;
    }
}