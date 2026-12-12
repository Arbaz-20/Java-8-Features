import java.util.*;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> nums = new LinkedList<>();
        nums.add(20);
        nums.addFirst(10);         // add at the beginning
        nums.addLast(30);          // add at the end
        System.out.println("List         : " + nums);

        System.out.println("First        : " + nums.getFirst());
        System.out.println("Last         : " + nums.getLast());

        nums.removeFirst();
        System.out.println("After remove : " + nums);
    }
}
