import java.util.*;

public class ForEachJava8 {
    public static void main(String[] args) {
        Map<String, Integer> stock = new TreeMap<>();
        stock.put("Pen", 50);
        stock.put("Pencil", 0);
        stock.put("Eraser", 25);

        // BiConsumer lambda: (key, value)
        stock.forEach((item, qty) ->
            System.out.println(item + " : " + qty));

        // Remove out-of-stock items in one line
        stock.values().removeIf(qty -> qty == 0);
        System.out.println("In stock: " + stock);
    }
}
