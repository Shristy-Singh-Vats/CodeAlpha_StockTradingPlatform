import java.io.*;
import java.util.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double balance = 100000;
    static final String FILE_NAME = "portfolio.txt";

    void buy(Stock s, int qty) {
        double cost = s.price * qty;
        if (balance >= cost) {
            holdings.put(s.symbol, holdings.getOrDefault(s.symbol, 0) + qty);
            balance -= cost;
            save();
            System.out.println("Bought " + qty + " shares of " + s.symbol);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void sell(Stock s, int qty) {
        int owned = holdings.getOrDefault(s.symbol, 0);
        if (owned >= qty) {
            holdings.put(s.symbol, owned - qty);
            balance += s.price * qty;
            save();
            System.out.println("Sold " + qty + " shares of " + s.symbol);
        } else {
            System.out.println("Not enough shares");
        }
    }

    void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write("Balance:" + balance);
            bw.newLine();
            for (String k : holdings.keySet()) {
                bw.write(k + ":" + holdings.get(k));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving portfolio");
        }
    }

    void show() {
        System.out.println("\n--- PORTFOLIO ---");
        holdings.forEach((k, v) -> System.out.println(k + " : " + v));
        System.out.println("Balance: " + balance);
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Portfolio pf = new Portfolio();

        Stock apple = new Stock("AAPL", 180);
        Stock google = new Stock("GOOGL", 140);

        while (true) {
            System.out.println("\n1.Buy  2.Sell  3.View  4.Exit");
            int choice = sc.nextInt();
            if (choice == 4) break;

            System.out.print("Stock (AAPL/GOOGL): ");
            Stock s = sc.next().equalsIgnoreCase("AAPL") ? apple : google;

            if (choice == 3) {
                pf.show();
                continue;
            }

            System.out.print("Quantity: ");
            int qty = sc.nextInt();

            if (choice == 1) pf.buy(s, qty);
            else if (choice == 2) pf.sell(s, qty);
        }
        sc.close();
    }
}
