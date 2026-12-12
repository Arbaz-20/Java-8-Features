public class LambdaCapture {
    public static void main(String[] args) throws Exception {
        String course = "Java 8";      // effectively final

        // Runnable is a functional interface: void run()
        Runnable task = () ->
            System.out.println("Learning " + course + " in "
                + Thread.currentThread().getName());

        Thread t = new Thread(task, "worker-1");
        t.start();
        t.join();

        // course = "Java 9";  // ERROR if uncommented:
        // a variable used inside a lambda must be
        // final or effectively final
    }
}
