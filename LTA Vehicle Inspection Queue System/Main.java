import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);// input object for user input

        VehicleQueue vq = new VehicleQueue(10);// create a vehicle queue with a maximum size of 10

        int choice;

        do {

            System.out.println("\nWelcome to the LTA Vehicle Inspection Queue System");
            System.out.println("\nPlease select an option:");

            System.out.println("1. Enqueue Vehicle");
            System.out.println("2. Dequeue Vehicle");
            System.out.println("3. Front of Queue");
            System.out.println("4. Print Vehicle Queue");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            input.nextLine();// consume the newline character after the integer input

            switch (choice) {

                case 1:

                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNo = input.nextLine();

                    Vehicle Car = new Vehicle(vehicleNo);

                    vq.enqueue(Car);// add the vehicle to the queue

                    break;

                case 2:

                    vq.dequeue();// remove the vehicle at the front of the queue

                    break;

                case 3:

                    vq.frontVehicle();// display the vehicle at the front of the queue

                    break;

                case 4:

                    vq.printQueue();// display all vehicles in the queue

                    break;

                case 5:

                    System.out.println("Program terminated.");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);// loop until user chooses to exit

        input.close();
    }
}