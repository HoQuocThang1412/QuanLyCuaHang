public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private int stock; // Số lượng tồn kho
    private String category;
    private double discountPercent; // % giảm giá (ví dụ: 10.0 cho 10%)

    public Product(int id, String name, String description, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.discountPercent = 0.0; // Mặc định không giảm giá
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    // Phương thức tính giá sau khi đã giảm giá
    public double getFinalPrice() {
        return price * (1 - discountPercent / 100);
    }

    @Override
    public String toString() {
        return "Ten: " + name +
                ", Gia: " + String.format("%.0f", price) + " VND" +
                ", Ton kho: " + stock +
                ", Danh muc: " + category +
                ", Giam gia: " + discountPercent + "%" +
                ", Gia cuoi: " + String.format("%.0f", getFinalPrice()) + " VND";
    }
}