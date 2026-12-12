import java.util.*;

public class CollectionsTour {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("Java");                  // duplicate allowed
        System.out.println("List  : " + list);

        Set<String> set = new HashSet<>(list);  // removes duplicate
        System.out.println("Set   : " + set);

        Queue<String> queue = new LinkedList<>(list);
        System.out.println("Queue : first out -> " + queue.poll());

        Map<String, Integer> map = new HashMap<>();
        map.put("Java", 1995);
        map.put("Python", 1991);
        System.out.println("Map   : " + map);
    }
}
