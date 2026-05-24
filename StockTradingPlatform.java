import java.util.Scanner;

class Stock {
    String stockName;
    double price;

    Stock(String stockName, double price) {
        this.stockName = stockName;
        this.price = price;
    }
}

class Portfolio {
    int quantity = 0;
    double balance = 10000; 
    void buyStock(Stock stock, int qty) {
        double total = stock.price * qty;

        if (total <= balance) {
            balance -= total;
            quantity += qty;

            System.out.println("Stock Purchased Successfully!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void sellStock(Stock stock, int qty) {
        if (qty <= quantity) {
            balance += stock.price * qty;
            quantity -= qty;

            System.out.println("Stock Sold Successfully!");
        } else {
            System.out.println("Not enough stocks to sell!");
        }
    }

    void displayPortfolio(Stock stock) {
        System.out.println("\n----- Portfolio -----");
        System.out.println("Stock Name: " + stock.stockName);
        System.out.println("Owned Shares: " + quantity);
        System.out.println("Balance: ₹" + balance);
        System.out.println("Portfolio Value: ₹" + (quantity * stock.price));
    }
}

public class StockTradingPlatform{
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Stock stock = new Stock("TCS", 3500);
            
            Portfolio p = new Portfolio();
            
            int choice;
            
            do {
                System.out.println("\n===== STOCK TRADING PLATFORM =====");
                System.out.println("1. View Market Data");
                System.out.println("2. Buy Stock");
                System.out.println("3. Sell Stock");
                System.out.println("4. View Portfolio");
                System.out.println("5. Exit");
                
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                
                switch(choice) {
                    
                    case 1 -> {
                        System.out.println("\nStock: " + stock.stockName);
                        System.out.println("Price: ₹" + stock.price);
                    }
                        
                    case 2 -> {
                        System.out.print("Enter quantity to buy: ");
                        int buyQty = sc.nextInt();
                        p.buyStock(stock, buyQty);
                    }
                        
                    case 3 -> {
                        System.out.print("Enter quantity to sell: ");
                        int sellQty = sc.nextInt();
                        p.sellStock(stock, sellQty);
                    }
                        
                    case 4 -> p.displayPortfolio(stock);
                        
                    case 5 -> System.out.println("Exiting...");
                        
                    default -> System.out.println("Invalid Choice");
                }
                
            } while(choice != 5);
        }
    }
}