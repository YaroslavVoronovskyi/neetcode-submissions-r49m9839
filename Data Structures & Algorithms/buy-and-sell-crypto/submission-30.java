class Solution {
    public int maxProfit(int[] prices) {
        int size = prices.length;
        int result = 0;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                result = Math.max(result, prices[j] - prices[i]);
            }
        }
        return result;
    }
}
