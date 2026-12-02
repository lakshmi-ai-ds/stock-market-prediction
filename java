public class StockPrediction {

    public static void main(String[] args) {

        // Previous stock prices
        double[] prices = {100, 110, 120, 130, 140};

        int n = prices.length;

        double sumX = 0, sumY = 0;
        double sumXY = 0, sumX2 = 0;

        // Calculate values
        for (int i = 0; i < n; i++) {
            sumX += i + 1;
            sumY += prices[i];
            sumXY += (i + 1) * prices[i];
            sumX2 += (i + 1) * (i + 1);
        }

        // Linear Regression formula
        double m = (n * sumXY - sumX * sumY) /
                   (n * sumX2 - sumX * sumX);

        double c = (sumY - m * sumX) / n;

        // Predict next day's stock price
        double nextDay = n + 1;
        double prediction = m * nextDay + c;

        System.out.println("Stock Market Prediction");
        System.out.println("-----------------------");

        System.out.println("Previous Stock Prices:");

        for (double price : prices) {
            System.out.println(price);
        }

        System.out.println("Predicted Next Day Price: " + prediction);
    }
}
