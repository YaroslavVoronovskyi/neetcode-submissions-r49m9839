class Solution {
    public List<List<Integer>> fourSum(int[] numbers, int target) {
        Set<List<Integer>> result = new HashSet<>();
        int size = numbers.length;
        Arrays.sort(numbers);
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                for (int k = j + 1; k < size; k++) {
                    for (int m = k + 1; m < size; m++) {
                        if (numbers[i] + numbers[j] + 0L + numbers[k] + numbers[m] == target) {
                            result.add(List.of(numbers[i], numbers[j], numbers[k], numbers[m]));
                        }
                    }
                }
            }
        }
        return new ArrayList(result);
    }
}