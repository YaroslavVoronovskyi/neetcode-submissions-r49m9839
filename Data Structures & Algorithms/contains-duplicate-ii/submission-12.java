class Solution {
    public boolean containsNearbyDuplicate(int[] numbers, int key) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int index = 0; index < numbers.length; index++) {
            if (map.containsKey(numbers[index]) && index - map.get(numbers[index]) <= key) {
                return true;
            }
            map.put(numbers[index], index);
        }
        return false;
    }
}