
import java.util.List;

public final class ImmutableClass {
    private final int id;
    private final String name;
    private final List<String> list;

    public ImmutableClass(int id, String name, List<String> list) {
        this.id = id;
        this.name = name;
        this.list = List.copyOf(list);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getList() {
        return List.copyOf(list);
    }
}
