@FunctionalInterface
interface Calculator {
    void calculate();
}

class Cisco {
    public static void main(String[] args) {
        Calculator c = () -> System.out.println("Calculating...");
        c.calculate();
    }
}
