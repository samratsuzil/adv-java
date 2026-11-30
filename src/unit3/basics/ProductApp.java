package unit3.basics;

public class ProductApp {
    public static void main(String[] args) {
        ProductBean item = new ProductBean();
        item.setProductCode("PRD-101");
        item.setProductName("Mechanical Keyboard");
        item.setPrice(89.99);
        item.setAvailable(true);

        System.out.println("Loaded Item: " + item.getProductName() + " ($" + item.getPrice() + ")");
        System.out.println("In Stock: " + item.isAvailable());
        System.out.println(item);
    }
}
