public class Product {
    private int product_Id;
    private String product_name;
    private Double product_price;
    private int stocklevel;
    public Product(int product_Id, String product_name, Double product_price, int stocklevel) {
        this.product_Id = product_Id;
        this.product_name = product_name;
        this.product_price = product_price;
        this.stocklevel = stocklevel;
    }
    public int getProduct_Id() {
        return product_Id;
    }

    public void setProduct_Id(int product_Id) {
        this.product_Id = product_Id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public Double getProduct_price() {
        return product_price;
    }

    public void setProduct_price(Double product_price) {
        this.product_price = product_price;
    }

    public int getStocklevel() {
        return stocklevel;
    }

    public void setStocklevel(int stocklevel) {
        this.stocklevel = stocklevel;
    }



    @Override
    public String toString() {
        return "Product{" +
                "product_Id=" + product_Id +
                ", product_name='" + product_name + '\'' +
                ", product_price=" + product_price +
                ", stocklevel=" + stocklevel +
                '}';
    }
}
