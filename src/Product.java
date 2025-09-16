import java.util.*;

class Product {
    private String id;
    private String name;
    private double price;
    private String status; // "available", "out_of_stock", "discontinued"

    public Product(String id, String name, double price, String status) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Price: " + price + ", Status: " + status;
    }
}