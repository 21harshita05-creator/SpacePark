package generics;
import java.util.ArrayList;
import java.util.List;
public class GenericRepository<T> {
    private final ArrayList<T> records = new ArrayList<>();
    public void add(T record) { records.add(record); }
    public List<T> getAll() { return new ArrayList<>(records); }
    public static void main(String[] args) {
        GenericRepository<String> repository = new GenericRepository<>();
        repository.add("Car"); repository.add("Bike");
        System.out.println(repository.getAll());
    }
}