package collections;
import java.util.ArrayList;
import java.util.Iterator;
public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<String> users = new ArrayList<>();
        users.add("Customer"); users.add("Admin"); users.add("Operator");
        Iterator<String> iterator = users.iterator();
        while (iterator.hasNext()) System.out.println(iterator.next());
    }
}