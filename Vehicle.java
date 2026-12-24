interface Vehicle {
    static void fuel() {
        System.out.println("Vehicle needs fuel");
    }
}

class Car implements Vehicle {
    public static void main(String[] args) {
        Vehicle.fuel();
    }
}
