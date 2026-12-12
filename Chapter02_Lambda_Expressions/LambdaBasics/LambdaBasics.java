public class LambdaBasics {

    interface Greeting { void sayHello(); }
    interface Square   { int calc(int x); }
    interface Adder    { int add(int a, int b); }

    public static void main(String[] args) {
        // 1. No parameter
        Greeting g = () -> System.out.println("Hello, students!");
        g.sayHello();

        // 2. One parameter (brackets optional)
        Square sq = x -> x * x;
        System.out.println("Square of 7 = " + sq.calc(7));

        // 3. Two parameters
        Adder add = (a, b) -> a + b;
        System.out.println("10 + 20 = " + add.add(10, 20));

        // 4. Block body with return statements
        Adder bigger = (a, b) -> {
            if (a > b) return a;
            return b;
        };
        System.out.println("Bigger = " + bigger.add(15, 9));
    }
}
