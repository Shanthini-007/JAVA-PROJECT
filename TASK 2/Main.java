
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock stocks[] = {
            new Stock("Apple", 200),
            new Stock("Google", 300),
            new Stock("Amazon", 150)
        };

        User user = new User("Arun", 1000, 3);

        Transaction history[] = new Transaction[100];
        int count = 0;

        while (true) {

            System.out.println("\n1. Display Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                for (int i = 0; i < stocks.length; i++) {
                    stocks[i].display();
                }

            } else if (choice == 2) {

                System.out.println("Enter stock number (0-2):");
                int index = sc.nextInt();

                System.out.println("Enter quantity:");
                int qty = sc.nextInt();

                if (index >= 0 && index < stocks.length) {
                    if (user.buyStock(stocks[index], index, qty)) {

                        double amount = stocks[index].price * qty;

                        history[count] = new Transaction(
                            "Bought", stocks[index].name, qty, amount);

                        count++;

                        System.out.println("Stock Bought Successfully");

                    } else {
                        System.out.println("Insufficient Balance or Invalid Quantity");
                    }
                } else {
                    System.out.println("Invalid Stock Number");
                }

            } else if (choice == 3) {

                System.out.println("Enter stock number (0-2):");
                int index = sc.nextInt();

                System.out.println("Enter quantity:");
                int qty = sc.nextInt();

                if (index >= 0 && index < stocks.length) {
                    if (user.sellStock(stocks[index], index, qty)) {

                        double amount = stocks[index].price * qty;

                        history[count] = new Transaction(
                            "Sold", stocks[index].name, qty, amount);

                        count++;

                        System.out.println("Stock Sold Successfully");

                    } else {
                        System.out.println("Invalid Quantity or Not Enough Stocks");
                    }
                } else {
                    System.out.println("Invalid Stock Number");
                }

            } else if (choice == 4) {

                user.displayPortfolio(stocks);

            } else if (choice == 5) {

                for (int i = 0; i < count; i++) {
                    history[i].display();
                }

            } else if (choice == 6) {

                System.out.println("Thank You!");
                break;

            } else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
