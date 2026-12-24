class School {
    interface Student {
        void study();
    }
}

class Main implements School.Student {
    public void study() {
        System.out.println("Student is studying");
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.study();
    }
}
