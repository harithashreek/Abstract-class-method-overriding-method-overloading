interface Vehicle {
    private void message() {
        System.out.println("Welcome");
    }

    default void start() {
        message();
        System.out.println("Vehicle is starting");
    }
}

class Car implements Vehicle {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}
