package restaurantsystem;


import java.util.NoSuchElementException;

public class OrderQueueList<T> {
    private OrderNode<T> front;
    private OrderNode<T> rear;
    private int counter;

    public OrderQueueList() {
        front = null;
        rear = null;
        counter = 0;
    }

    // size
    public int size() {
        return counter;
    }

    // isEmpty
    public boolean isEmpty() {
        return counter == 0;
    }

    // enqueue / add to rear
    public void enqueue(T element) {
        OrderNode<T> newNode = new OrderNode<>(element);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        counter++;
    }

    // dequeue / remove from front
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty!");
        }
        T result = front.data;
        front = front.next;
        counter--;

        if (front == null) {
            rear = null;
        }
        return result;
    }

    // first / show first element
    public T first() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty!");
        }
        return front.data;
    }

    // last element
    public T last() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty!");
        }
        return rear.data;
    }

    // display all elements
    public void Display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        OrderNode<T> current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println();
    }

    // clear all elements
    public void clear() {
        front = null;
        rear = null;
        counter = 0;
    }

    // search a food request by id
    public void search(int id) {
        if (isEmpty()) {
            System.out.println("Queue is empty! Request Not Found!");
            return;
        }

        OrderNode<T> current = front;
        while (current != null) {
            if (current.data instanceof FoodRequest req) {
                if (req.getRequest_id() == id) {
                    System.out.println("Request Found: " + req);
                    return;
                }
            }
            current = current.next;
        }

        System.out.println("Request Not Found!");
    }
}
