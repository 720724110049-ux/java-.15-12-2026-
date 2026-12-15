class Product {
    protected int id;
    protected String name;
    protected double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price; // Base level returns the original product price
    }
}

class ElectronicProduct extends Product {
    protected int warrantyMonths;
    protected String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() * 1.18; // Adds 18% GST to the base price
    }
}

class Smartphone extends ElectronicProduct {
    private int ramGB;
    private int storageGB;
    private int batteryMah;
    private double exchangeDiscount;

    Smartphone(int id, String name, double price, int warrantyMonths,
               String brand, int ramGB, int storageGB, int batteryMah,
               double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ramGB = ramGB;
        this.storageGB = storageGB;
        this.batteryMah = batteryMah;
        this.exchangeDiscount = exchangeDiscount;
    }

    @Override
    double finalPrice() {
        // First ElectronicProduct adds GST; Smartphone then subtracts exchange discount.
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warrantyMonths + " months");
        System.out.println("RAM: " + ramGB + " GB");
        System.out.println("Storage: " + storageGB + " GB");
        System.out.println("Battery: " + batteryMah + " mAh");
        System.out.printf("Final Price: Rs. %.2f%n", finalPrice());
    }
}

public class Q5_OnlineShoppingProductChain {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone(
            201, "Galaxy Smartphone", 30000, 12, "Samsung",
            8, 128, 5000, 3000);
        phone.display();
    }
}
