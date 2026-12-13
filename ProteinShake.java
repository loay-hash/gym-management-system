public class ProteinShake implements Billable {
    private String productName;
    private double price;
    public ProteinShake(String productName, double price) {
        setProductName(productName);
        setPrice(price);
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            System.out.println("Invalid product name");
        } else {
            this.productName = productName;
        }
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Invalid product price");
        } else {
            this.price = price;
        }
    }

    @Override
    public double calculateBill() {
        return price;
    }
}
