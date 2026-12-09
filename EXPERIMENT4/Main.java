import java.util.*;

class Car {
    String model, color;

    Car() {
        model = null;
        color = null;
    }

    Car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    void start() {
        System.out.println(model + " (" + color + ") has started.");
    }

    void stop() {
        System.out.println(model + " (" + color + ") has stopped.");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Car> cars = new ArrayList<>();

        System.out.println("Name: G.thulasi");
        System.out.println("Register No: 2117250020485");

        int choice;

        do {
            System.out.println("\n1. Create Car");
            System.out.println("2. Create Default Car");
            System.out.println("3. Start Car");
            System.out.println("4. Stop Car");
            System.out.println("5. Change Color");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter color: ");
                    String color = sc.nextLine();
                    cars.add(new Car(model, color));
                    System.out.println("Car created.");
                    break;

                case 2:
                    cars.add(new Car());
                    System.out.println("Default car created.");
                    break;

                case 3:
                case 4:
                    if (cars.isEmpty()) {
                        System.out.println("No cars available.");
                        break;
                    }
                    System.out.print("Enter car number (1-" + cars.size() + "): ");
                    int n = sc.nextInt();

                    if (n >= 1 && n <= cars.size()) {
                        if (choice == 3)
                            cars.get(n - 1).start();
                        else
                            cars.get(n - 1).stop();
                    } else {
                        System.out.println("Invalid car number.");
                    }
                    break;

                case 5:
                    System.out.print("Enter car number: ");
                    n = sc.nextInt();
                    sc.nextLine();

                    if (n >= 1 && n <= cars.size()) {
                        System.out.print("Enter new color: ");
                        cars.get(n - 1).color = sc.nextLine();
                    } else {
                        System.out.println("Invalid car number.");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        sc.close();
    }
}
