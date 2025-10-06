import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class MyLinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> source = new LinkedList<>();

        source.add("Apple");
        source.add("Banana");

        source.add("Mango");

        LinkedList<String> fruits = new LinkedList<>(source);

        source.add("kiwi");

        System.out.println("fruits = " + fruits);

        System.out.println("source = " + source);

        fruits.addFirst("Lichi");
        System.out.println("fruits = " + fruits);
        fruits.offer("Orange");
        System.out.println("fruits = " + fruits);

        fruits.add(2,"Pineapple");
        System.out.println("fruits = " + fruits);
        fruits.addAll(source);
        System.out.println("fruits = " + fruits);
        fruits.addAll(0,source);
        System.out.println("fruits = " + fruits);
        //fruits.clear();

       // List<String> stringList = new LinkedList<>(fruits);

        String replaced = fruits.set(2,"Grapes");
        System.out.println("fruits = " + fruits);
        System.out.println("replaced = " + replaced);

        System.out.println("fruits.remove(\"Apple\") = " + fruits.remove("Apple"));
        System.out.println("fruits = " + fruits);
        fruits.removeAll(source);
        System.out.println("source = " + source);
        System.out.println("fruits = " + fruits);
        Object[] array = fruits.toArray();
        String[] fruitsArray = fruits.toArray(new String[0]);
        System.out.println("fruitsArray = " + Arrays.toString(fruitsArray));
        System.out.println("Arrays.toString(array) = " + Arrays.toString(array));
        List<String> subList =  fruits.subList(1,4);
        System.out.println("subList = " + subList);

        fruits.push("Orange");
        System.out.println("fruits = " + fruits);
        String popped = fruits.pop();
        System.out.println("popped = " + popped);
        System.out.println("fruits = " + fruits);


    }
}
