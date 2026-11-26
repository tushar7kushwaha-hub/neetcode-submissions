class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int maxPro = 0;
        for(int p:prices){
            min = Math.min(min, p);
            maxPro = Math.max(maxPro, p-min);
        }
        return maxPro;
    }
}
