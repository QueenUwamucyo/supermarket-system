package supermarket;

public interface Sellable {
    void processSale(int quantitySold);
    double calculateFinalPrice();
    void printReceipt(Customer customer, Order order);
}
