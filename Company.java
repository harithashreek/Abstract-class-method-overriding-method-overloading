interface Payment {
    void pay();
    void refund();
}

class UPI implements Payment {
    public void pay() {
        System.out.println("Payment through UPI");
    }

    public void refund() {
        System.out.println("UPI refund processed");
    }
}

class Company {
    public static void main(String[] args) {
        UPI u = new UPI();
        u.pay();
        u.refund();
    }
}
