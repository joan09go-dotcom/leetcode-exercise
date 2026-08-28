class Solution {
    public int maxProfit(int[] prices) {
        ArrayList<Integer>arr = new ArrayList<>();
        for(int i = 0; i < prices.length - 1; i++){
            if(prices[i+1] > prices[i]){
                arr.add(prices[i]);
                arr.add(prices[i+1]);
            }
        }

        int maxProfit = 0;
        for(int j = 0; j < arr.size(); j+=2){ 
            int buy = arr.get(j);
            int sell = arr.get(j+1);
            maxProfit += sell - buy;
        }

        return maxProfit;
    }
}