package restaurantsystem;


public class FoodRequest {
    private int request_id;
    private String customer_name;
    private String dish_name;
    private double price;

    public FoodRequest(int request_id, String customer_name, String dish_name, double price) {
        this.request_id = request_id;
        this.customer_name = customer_name;
        this.dish_name = dish_name;
        this.price = price;
    }

    public int getRequest_id() {
        return request_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getDish_name() {
        return dish_name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Request ID: " + request_id +
                ", Customer Name: " + customer_name +
                ", Dish: " + dish_name +
                ", Price: " + price;
    }
}
