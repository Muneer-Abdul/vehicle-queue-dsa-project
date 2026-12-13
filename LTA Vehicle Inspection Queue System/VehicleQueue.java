
public class VehicleQueue {

    private Vehicle[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public VehicleQueue(int capacity) {
        this.capacity = capacity;
        queue = new Vehicle[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Enqueue: Add a vehicle to the queue
    public void enqueue(Vehicle vehicle) {

        if (size == capacity) {
            System.out.println("Queue is full. Cannot add vehicle.");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = vehicle;
        size++;

        System.out.println("Vehicle " + vehicle.getVehicleNo()
                + " added to the inspection queue.");
    }

    // Dequeue: Remove the vehicle at the front
    public void dequeue() {

        if (size == 0) {
            System.out.println("Queue is empty. No vehicle to remove.");
            return;
        }

        Vehicle removedVehicle = queue[front];

        System.out.println("Vehicle "
                + removedVehicle.getVehicleNo()
                + " removed from the inspection queue.");

        queue[front] = null;
        front = (front + 1) % capacity;
        size--;
    }

    // Display the vehicle at the front
    public void frontVehicle() {

        if (size == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("Vehicle at the front of the queue: "
                + queue[front].getVehicleNo());
    }

    // Display all vehicles in the queue
    public void printQueue() {

        if (size == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("\nVehicles in the inspection queue:");

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;

            System.out.println((i + 1) + ". "
                    + queue[index].getVehicleNo());
        }
    }
}
