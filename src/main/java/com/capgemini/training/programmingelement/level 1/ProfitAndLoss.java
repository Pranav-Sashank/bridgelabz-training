public class ProfitAndLoss {
    public static void main(String[] args) {
        int costPrice = 129, sellingPrice = 191;
        int profit = sellingPrice - costPrice;
        double profitPercentage = profit * 100.0 / costPrice;
        System.out.printf("The Cost Price is INR %s and Selling Price is INR %s%nThe Profit is INR %s and the Profit Percentage is %s%%%n",
                costPrice, sellingPrice, profit, profitPercentage);
    }
}
