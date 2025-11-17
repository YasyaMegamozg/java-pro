package lecture3;
import java.util.Map;
import java.util.TreeMap;

public class CustomerService {

    private final TreeMap<Customer, String> map = new TreeMap<>(
            (c1, c2) -> Long.compare(c1.getScores(), c2.getScores())
    );

    public void add(Customer customer, String data) {
        map.put(new Customer(customer), data);
    }

    public Map.Entry<Customer, String> getSmallest() {
        Map.Entry<Customer, String> entry = map.firstEntry();
        if (entry == null) return null;

        return Map.entry(new Customer(entry.getKey()), entry.getValue());
    }

    public Map.Entry<Customer, String> getNext(Customer customer) {
        Map.Entry<Customer, String> entry = map.higherEntry(customer);
        if (entry == null) return null;

        return Map.entry(new Customer(entry.getKey()), entry.getValue());
    }
}


