import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("Ali", "Leyla", "Misha", "Nigar", "Anar", "Kamran");
        System.out.println(names.stream().filter(name->name.startsWith("A")).toList());


        List<Integer>numbers=Arrays.asList(2, 4, 6, 8, 10);
        System.out.println(numbers.stream().map(number->number*number).toList());


        List<String>words=Arrays.asList("apple", "banana", "avocado", "apricot", "berry");
        System.out.println(words.stream().filter(word->word.startsWith("a")).count());


        List<Integer>number=Arrays.asList(5, 12, 7, 20, 25, 30, 3);
        System.out.println(number.stream().filter(n->n>10).map(n->n*2).toList());
        System.out.println(number.stream().filter(n->n>10).map(n->n*2).count());





    }
}
