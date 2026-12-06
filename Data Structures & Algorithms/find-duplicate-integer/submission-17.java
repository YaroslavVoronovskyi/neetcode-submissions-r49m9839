class Solution {
    public int findDuplicate(int[] numbers) {
        int result = 0;
        Set<Integer> set = new HashSet<>();
        for (int index = 0; index < numbers.length; index++) {
            if (set.contains(numbers[index])) {
                result = numbers[index];
            }
            set.add(numbers[index]);
        }
        return result;
    }
}

