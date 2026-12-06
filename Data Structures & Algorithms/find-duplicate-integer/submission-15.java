class Solution {
    public int findDuplicate(int[] numbers) {
        int result = 0;
        int size = numbers.length;
        for (int outer = 0; outer < size; outer++) {
            for (int inner = outer + 1; inner < size; inner++) {
                if (numbers[outer] == numbers[inner]) {
                    result = numbers[outer];
                }
            }
        }
        return result;
    }
}

