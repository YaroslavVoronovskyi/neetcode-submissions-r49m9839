class Solution {
    public int findDuplicate(int[] numbers) {
        int slow = 0;
        int fast = 0;
        while (true) {
            slow = numbers[slow];
            fast = numbers[numbers[fast]];
            if (slow == fast) {
                break;
            }
        }

        int secondSlow = 0;
        while (true) {
            slow = numbers[slow];
            secondSlow = numbers[secondSlow];
            if (slow == secondSlow) {
                return slow;
            }
        }
    }
}
