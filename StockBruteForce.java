<<<<<<< HEAD
public class StockBruteForce {
    public static void main(String[] args) {

        int[] prices = {7, 2, 5, 1, 8, 3, 9};

        int maxProfit = 0;
        int buyPrice = prices[0];
        int sellPrice = prices[0];

        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = prices[i];
                    sellPrice = prices[j];
                }
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}
=======
public class StockBruteForce {
    public static void main(String[] args) {

        int[] prices = {7, 2, 5, 1, 8, 3, 9};

        int maxProfit = 0;
        int buyPrice = prices[0];
        int sellPrice = prices[0];

        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = prices[i];
                    sellPrice = prices[j];
                }
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}
>>>>>>> origin/main
