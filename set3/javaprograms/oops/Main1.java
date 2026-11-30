abstract class Product {
    int productId;
    String productName;
    double price;
    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
    abstract double calculateDiscount();
}
class Electronics extends Product {
    Electronics(int productId, String productName, double price) {
        super(productId, productName, price);
    }
    double calculateDiscount() {
        return price * 0.10;
    }
}
public class Main1 {
    public static void main(String[] args) {
        Electronics e = new Electronics(201, "Laptop", 45000);
        double discount = e.calculateDiscount();
        System.out.println("Original Price: " + e.price);
        System.out.println("Discount: " + discount);
        System.out.println("Final Price: " + (e.price - discount));
    }
}