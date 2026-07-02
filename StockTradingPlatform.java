package codealpha;

import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> portfolio = new ArrayList<>();

        double balance = 2000;

        int choice;

        Stock microsoft = new Stock("Microsoft", 500);
        Stock amazon = new Stock("Amazon", 350);
        Stock nvidia = new Stock("Nvidia", 700);

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Microsoft Stock ($500)");
            System.out.println("3. Buy Amazon Stock ($350)");
            System.out.println("4. Buy Nvidia Stock ($700)");
            System.out.println("5. Sell Stock");
            System.out.println("6. View Portfolio");
            System.out.println("7. View Balance");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.println("\n----- MARKET DATA -----");
                System.out.println("Microsoft : $500");
                System.out.println("Amazon    : $350");
                System.out.println("Nvidia    : $700");
                break;

            case 2:

                if (balance >= microsoft.price) {
                    portfolio.add(microsoft);
                    balance -= microsoft.price;
                    System.out.println("Microsoft Stock Purchased!");
                } else {
                    System.out.println("Insufficient Balance!");
                }
                break;

            case 3:

                if (balance >= amazon.price) {
                    portfolio.add(amazon);
                    balance -= amazon.price;
                    System.out.println("Amazon Stock Purchased!");
                } else {
                    System.out.println("Insufficient Balance!");
                }
                break;

            case 4:

                if (balance >= nvidia.price) {
                    portfolio.add(nvidia);
                    balance -= nvidia.price;
                    System.out.println("Nvidia Stock Purchased!");
                } else {
                    System.out.println("Insufficient Balance!");
                }
                break;

            case 5:

                if (portfolio.isEmpty()) {
                    System.out.println("Portfolio Empty.");
                    break;
                }

                System.out.print("Enter Stock Name To Sell: ");
                String sellName = sc.next();

                boolean found = false;

                for (int i = 0; i < portfolio.size(); i++) {

                    if (portfolio.get(i).name.equalsIgnoreCase(sellName)) {

                        balance += portfolio.get(i).price;

                        System.out.println(
                                portfolio.get(i).name + " Stock Sold Successfully!");

                        portfolio.remove(i);

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Stock Not Found.");
                }

                break;

            case 6:

                System.out.println("\n----- YOUR PORTFOLIO -----");

                double totalValue = 0;

                if (portfolio.isEmpty()) {
                    System.out.println("No Stocks Purchased Yet.");
                } else {

                    for (Stock stock : portfolio) {

                        System.out.println(stock.name + " : $" + stock.price);
                        totalValue += stock.price;
                    }

                    System.out.println("Portfolio Value: $" + totalValue);
                }

                break;

            case 7:

                System.out.println("Current Balance: $" + balance);
                break;

            case 8:

                System.out.println("Thank You For Using Stock Trading Platform.");
                break;

            default:

                System.out.println("Invalid Choice.");
            }

        } while (choice != 8);

        sc.close();
    }
}