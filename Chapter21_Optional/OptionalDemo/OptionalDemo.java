import java.util.*;

public class OptionalDemo {
    static Map<Integer, String> users = new HashMap<>();
    static {
        users.put(1, "Kiran");
        users.put(2, "Lata");
    }

    // Return Optional instead of null
    static Optional<String> findUser(int id) {
        return Optional.ofNullable(users.get(id));
    }

    public static void main(String[] args) {
        Optional<String> u1 = findUser(1);
        Optional<String> u9 = findUser(9);

        System.out.println("isPresent : " + u1.isPresent());
        System.out.println("orElse    : " + u9.orElse("Guest"));

        u1.ifPresent(name -> System.out.println("Hello " + name));

        String upper = findUser(2).map(String::toUpperCase)
                                  .orElse("NOT FOUND");
        System.out.println("map       : " + upper);

        String result = findUser(1)
                .filter(n -> n.startsWith("Z"))
                .orElseGet(() -> "No Z-name found");
        System.out.println("filter    : " + result);

        try {
            findUser(9).orElseThrow(() ->
                new IllegalArgumentException("User 9 missing"));
        } catch (IllegalArgumentException e) {
            System.out.println("Exception : " + e.getMessage());
        }
    }
}
