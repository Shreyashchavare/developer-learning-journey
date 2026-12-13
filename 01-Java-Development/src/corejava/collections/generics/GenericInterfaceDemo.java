package corejava.collections.generics;

import java.util.HashMap;
import java.util.Map;

interface Repository<T, ID> {
    void save(ID id, T entity);
    T findById(ID id);
}

// Implementation 1: Binding concrete types
class InMemoryUserRepo implements Repository<String, Long> {
    private final Map<Long, String> store = new HashMap<>();

    @Override
    public void save(Long id, String user) {
        store.put(id, user);
    }

    @Override
    public String findById(Long id) {
        return store.get(id);
    }
}

public class GenericInterfaceDemo {
    public static void main(String[] args) {
        Repository<String, Long> repo = new InMemoryUserRepo();
        repo.save(101L, "Alice");
        System.out.println("Found: " + repo.findById(101L));
    }
}
