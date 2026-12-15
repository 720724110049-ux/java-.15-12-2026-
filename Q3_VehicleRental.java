class Vehicle {
    protected String registrationNumber;
    protected String brand;
    protected double rentPerDay;

    Vehicle() {
        this("Not Assigned", "Not Assigned", 0.0);
    }

    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle constructor called.");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle other) {
        this(other.registrationNumber, other.brand, other.rentPerDay);
    }
}

class Car extends Vehicle {
    private int seats;
    private boolean ac;

    Car() {
        super();
        System.out.println("Car no-argument constructor called.");
        seats = 0;
        ac = false;
    }

    Car(String registrationNumber, String brand, double rentPerDay,
        int seats, boolean ac) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Car parameterized constructor called.");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car other) {
        super(other);
        System.out.println("Car copy constructor called.");
        this.seats = other.seats;
        this.ac = other.ac;
    }

    double calculateRent(int days) {
        double rent = rentPerDay * days;
        return ac ? rent * 1.10 : rent;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.printf("Rent for %d days: Rs. %.2f%n", days, calculateRent(days));
    }
}

public class Q3_VehicleRental {
    public static void main(String[] args) {
        System.out.println("Creating a fully specified car:");
        Car car1 = new Car("TN38AB1234", "Hyundai", 1500, 5, true);

        System.out.println("\\nCreating a placeholder car:");
        Car car2 = new Car();

        System.out.println("\\nCloning the first car for another branch:");
        Car car3 = new Car(car1);

        System.out.println("\\nCar details:");
        car1.display(3);
        car3.display(2);
    }
}

/*
When a Car is created, the Vehicle constructor runs first because Java
automatically calls the parent constructor through super() before executing
the child constructor's body.
*/
