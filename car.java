class Car {

    String make;
    String model;
    int year;

    void displayInfo() {
        System.out.println("year:" + year + ", make:" + make + ", model:" + model);
    }

    public static void main(String[] args) {

        // Hardcoded object creation
        Car car1 = new Car();

        car1.year = 2022;
        car1.make = "Toyota";
        car1.model = "Camry";

        car1.displayInfo();
    }
}