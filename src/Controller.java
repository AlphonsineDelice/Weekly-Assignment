import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Controller {
    //HashMap<product_Id,product_name> product = new HashMap<product_Id, product_name>();
    List<Customer> customers = new ArrayList<>();
    List<Product> products = new ArrayList<>();


    public void placeOrder(int customer_id, int product_Id,String product_name, int order_quantity){
        Customer customer=null ;
        Product product=null;
        for(Customer foundCustomer : customers){
            if(foundCustomer.getCustomer_id()==customer_id){
                customer=foundCustomer;
            }
        }
        for(Product foundProduct: products){
            if(foundProduct.getProduct_Id()==product_Id){
                product=foundProduct;
            }
        }
        for(Product foundProduct: products){
            if(foundProduct.getProduct_name().equalsIgnoreCase(product_name) ){
                product=foundProduct;
            }
        }
        if (product==null) throw new IllegalArgumentException("The product not found")
        if (order_quantity> product.getStocklevel()){
            throw new RuntimeException("the stocklevel is low. only"+ product.getStocklevel()+ "is available");
        }
        double price = order_quantity* product.getProduct_price();
        Order order = new Order()
    }
}
