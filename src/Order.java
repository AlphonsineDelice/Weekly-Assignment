public class Order {
   private int order_id;
   private String order_status;
   private String order_items;
   private int order_quantity;

   //public Customer getCustomer(){
       //return customer;
   //}

    public Order(int order_id, String order_status, String order_items) {
        this.order_id = order_id;
        this.order_status = order_status;
        this.order_items = order_items;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public String getOrder_status() {
        return order_status;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }

    public String getOrder_items() {
        return order_items;
    }

    public void setOrder_items(String order_items) {
        this.order_items = order_items;
    }

    @Override
    public String toString() {
        return "Order{" +
                "order_id=" + order_id +
                ", order_status='" + order_status + '\'' +
                ", order_items='" + order_items + '\'' +
                ", order_quantity=" + order_quantity +
                '}';
    }
}
