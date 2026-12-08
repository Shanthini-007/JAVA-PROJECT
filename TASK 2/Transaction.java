
public class Transaction {
    String type;
    String stockName;
    int quantity;
    double amount;

    Transaction(String type, String stockName, int quantity, double amount) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.amount = amount;
    }

    void display() {
        System.out.println(type + " " + stockName
                + " - " + quantity + " - " + amount);
    }
}
