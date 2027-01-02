class Vehicle {
    void start() {
        System.out.println("Starting the vehicle");
    }
}

class ElectricCar extends Vehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Checking the battery and powering the electric motor");
    }
}

public class SuperMethodCall {
    public static void main(String[] args) {
        Vehicle vehicle = new ElectricCar();
        vehicle.start();
    }
}
