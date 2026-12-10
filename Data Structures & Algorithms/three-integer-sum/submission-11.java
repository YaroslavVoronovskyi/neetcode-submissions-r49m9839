class Solution {
    public List<List<Integer>> threeSum(int[] numbers) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(numbers);
        
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] > 0) {
                break;
            }
            if (index > 0 && numbers[index] == numbers[index - 1]) {
                continue;
            }
            int left = index + 1;
            int right = numbers.length - 1;
            while (left < right) {
                int sum = numbers[left] + numbers[right] + numbers[index];
                if (sum == 0) {
                    List<Integer> list = List.of(numbers[left], numbers[right], numbers[index]);
                    if (!result.contains(list)) {
                        result.add(list);
                        left++;
                        right--;
                        while (left < right && numbers[left] == numbers[left - 1]) {
                            left++;
                        }
                    }
                    } else if (sum > 0) {
                        right--;
                    } else if (sum < 0){
                        left++;                
                    }
                }
            }   
        return result;
    }
}
