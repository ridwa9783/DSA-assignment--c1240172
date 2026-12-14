package restaurantsystem;


public class OrderNode<T> {
    T data;
    OrderNode<T> next;

    public OrderNode(T data) {
        this.data = data;
        this.next = null;
    }
}
