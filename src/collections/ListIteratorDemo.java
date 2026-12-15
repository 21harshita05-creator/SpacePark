package collections;
import java.util.ArrayList;
import java.util.ListIterator;
public class ListIteratorDemo {
    public static void main(String[] args) {
        ArrayList<String> slots = new ArrayList<>();
        slots.add("A1"); slots.add("A2"); slots.add("A3");
        ListIterator<String> iterator = slots.listIterator();
        System.out.println("Forward traversal:");
        while (iterator.hasNext()) System.out.println(iterator.next());
        System.out.println("Backward traversal:");
        while (iterator.hasPrevious()) System.out.println(iterator.previous());
    }
}