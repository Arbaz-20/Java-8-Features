@FunctionalInterface
interface Calculator {
    int operate(int a, int b);      // the ONE abstract method

    default void info() {           // default methods are allowed
        System.out.println("I am a calculator");
    }
}

public class FunctionalDemo {

    // The behaviour is passed in as a parameter
    static int compute(int a, int b, Calculator c) {
        return c.operate(a, b);
    }

    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator mul = (a, b) -> a * b;
        Calculator pow = (a, b) -> (int) Math.pow(a, b);

        System.out.println("Add : " + compute(6, 3, add));
        System.out.println("Mul : " + compute(6, 3, mul));
        System.out.println("Pow : " + compute(6, 3, pow));
        System.out.println("Sub : " + compute(6, 3, (a, b) -> a - b));
        add.info();
    }
}
