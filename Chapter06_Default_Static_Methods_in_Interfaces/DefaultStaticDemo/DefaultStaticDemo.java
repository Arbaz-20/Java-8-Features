interface Vehicle {
    String name();                        // abstract

    default void start() {                // default method
        System.out.println(name() + " is starting...");
    }

    static int wheelsOf(String type) {    // static method
        return type.equals("bike") ? 2 : 4;
    }
}

class Car implements Vehicle {
    public String name() { return "Car"; }
}

class Bike implements Vehicle {
    public String name() { return "Bike"; }

    @Override
    public void start() {                 // overriding default
        System.out.println("Bike: kick start!");
    }
}

public class DefaultStaticDemo {
    public static void main(String[] args) {
        new Car().start();
        new Bike().start();
        System.out.println("Bike wheels: "
            + Vehicle.wheelsOf("bike"));
    }
}
