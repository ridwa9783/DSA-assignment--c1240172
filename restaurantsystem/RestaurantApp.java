package restaurantsystem;

import java.util.Scanner;

public class RestaurantApp {
    public static void main(String[] args) {
        OrderQueueList<FoodRequest> requests = new OrderQueueList<>();

        requests.enqueue(new FoodRequest(101, "Ahmed", "Rice", 5.00));
        requests.enqueue(new FoodRequest(102, "Amina", "Pizza", 8.00));
        requests.enqueue(new FoodRequest(103, "Ali", "Pasta", 6.00));

        // display all requests
        System.out.println("All Requests");
        requests.Display();

        // display first request
        System.out.println("First request");
        System.out.println(requests.first());

        // display last request
        System.out.println("Last Request: " + requests.last());

        // process first request
        System.out.println("Process first request: ");
        System.out.println(requests.dequeue());

        // count pending requests
        System.out.println("Count Pending requests: " + requests.size());

        // remaining requests
        System.out.println("Remaining Requests: ");
        requests.Display();

        // search a request
        Scanner input = new Scanner(System.in);
        System.out.print("Enter search id: ");
        int id = input.nextInt();
        requests.search(id);

        // clear all requests
        requests.clear();
        System.out.println("After clear: ");
        System.out.println("Remaining Requests: ");
        requests.Display();

        input.close();
    }
}
