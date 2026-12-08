
public class User {
    String name;
    double balance;
    int holdings[];

    User(String name, double balance, int n) {
        this.name = name;
        this.balance = balance;
        holdings = new int[n];
    }

    boolean buyStock(Stock s, int index, int qty) {
        double amount = s.price * qty;

        if (qty > 0 && balance >= amount) {
            balance = balance - amount;
            holdings[index] = holdings[index] + qty;
            return true;
        }

        return false;
    }

    boolean sellStock(Stock s, int index, int qty) {
        if (qty > 0 && holdings[index] >= qty) {
            balance = balance + (s.price * qty);
            holdings[index] = holdings[index] - qty;
            return true;
        }

        return false;
    }

    void displayPortfolio(Stock stocks[]) {
        System.out.println("User: " + name);
        System.out.println("Balance: " + balance);

        System.out.println("Portfolio:");

        for (int i = 0; i < stocks.length; i++) {
            System.out.println(stocks[i].name + " - " + holdings[i]);
        }
    }
}
