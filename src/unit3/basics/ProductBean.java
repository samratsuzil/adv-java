package unit3.basics;

import java.io.Serializable;

public class ProductBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productCode;
    private String productName;
    private double price;
    private boolean available;

    // 1. Public no-arg constructor
    public ProductBean() {
        this.productCode = "P000";
        this.productName = "Unnamed Product";
        this.price = 0.0;
        this.available = false;
    }

    // Parameterized constructor (optional convenience alongside no-arg constructor)
    public ProductBean(String productCode, String productName, double price, boolean available) {
        this.productCode = productCode;
        this.productName = productName;
        this.price = price;
        this.available = available;
    }

    // 2. Getters and Setters
    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Boolean getter uses 'is' prefix by convention
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "ProductBean{code='" + productCode + "', name='" + productName +
               "', price=" + price + ", available=" + available + "}";
    }
}
