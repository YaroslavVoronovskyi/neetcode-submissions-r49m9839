class Solution {
    private List<List<Integer>> result;
    private List<Integer> list;

    public List<List<Integer>> fourSum(int[] numbers, int target) {
        Arrays.sort(numbers);
        result = new ArrayList<>();
        list = new ArrayList<>();
        kSum(numbers, 4, 0, target);
        return result;
    }

    private void kSum(int[] numbers, int k, int start, long target) {
        int size = numbers.length;
        if (k == 2) {
            int left = start;
            int right = size - 1;
            while (left < right) {
                long sum = numbers[left] + numbers[right];
                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    result.add(new ArrayList<>(list));
                    result.get(result.size() - 1).add(numbers[left]);
                    result.get(result.size() - 1).add(numbers[right]);
                    left++;
                    right--;
                    while (left < right && numbers[left] == numbers[left - 1]) {
                        left++;
                    }
                    while (left < right && numbers[right] == numbers[right + 1]) {
                        right--;
                    }
                }
            }
            return;
        }
        for (int index = start; index < size - k + 1; index++) {
            if (index > start && numbers[index] == numbers[index - 1]) {
                continue;
            }
            list.add(numbers[index]);
            kSum(numbers, k - 1, index + 1, target - numbers[index]);
            list.remove(list.size() - 1);
        }
    }
}