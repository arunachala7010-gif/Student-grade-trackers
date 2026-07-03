import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] stocks = {"TCS", "INFY", "RELIANCE"};
        double[] prices = {3500, 1500, 2800};

        double balance = 100000;

        while (true) {
            System.out.println("\n1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\nMarket Data");
                for (int i = 0; i < stocks.length; i++) {
                    System.out.println(stocks[i] + " : Rs." + prices[i]);
                }
            } else if (choice == 2) {
                System.out.print("Enter Stock Number (1-3): ");
                int stockNo = sc.nextInt();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                double cost = prices[stockNo - 1] * qty;

                if (cost <= balance) {
                    balance -= cost;
                    System.out.println("Bought " + qty + " shares of " + stocks[stockNo - 1]);
                    System.out.println("Remaining Balance: Rs." + balance);
                } else {
                    System.out.println("Insufficient Balance");
                }
            } else if (choice == 3) {
                System.out.println("Thank You!");
                break;
            } else {
                System.out.println("Invalid Choice");
            }
        }
        sc.close();
    }
}
