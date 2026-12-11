class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int result = 0;
        int left = 0;
        int right = people.length - 1;
        while (left <= right) {
            if (people[left] + people[right] <= limit) {
                result++;
                left++;
                right--;
            } else {
                right--;
                result++;
            }
        }
        return result;
    }
}