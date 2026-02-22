import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("dogs");
        list.add("cats");

        ImmutableClass immutableClass = new ImmutableClass(1, "myImmutableClass", list);

        System.out.println("list contain of " + list.get(0) +  " and " + list.get(1));
        System.out.println(immutableClass.getName() + " contain of " + immutableClass.getList().get(0) + " and " + immutableClass.getList().get(1));

        list.set(0, "birds");
        list.set(1, "wolfs");

        System.out.println("list contain of " + list.get(0) +  " and " + list.get(1));
        System.out.println(immutableClass.getName() + " contain of " + immutableClass.getList().get(0) + " and " + immutableClass.getList().get(1));

        System.out.println(" Buy buy");


    }
}