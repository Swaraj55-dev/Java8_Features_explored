import java.util.*;
import java.util.stream.*;

// Functional Interface
@FunctionalInterface
interface Greeting {
    void sayHello();
}

// Interface with Default Method
interface Demo {
    default void show() {
        System.out.println("This is a default method inside interface.");
    }
}

public class Java8FeaturesDemo implements Demo {

    public static void main(String[] args) {



        // 1️ Lambda Expression
        System.out.println("1. Lambda Expression:");
        Greeting g = () -> System.out.println("Hello from Lambda Expression!");
        g.sayHello();
        System.out.println();

        // 2️ Functional Interface
        System.out.println("2. Functional Interface:");
        Greeting greet = () -> System.out.println("Functional Interface implemented using Lambda.");
        greet.sayHello();
        System.out.println();

        // 3️ Stream API
        System.out.println("3. Stream API (Filter numbers > 25):");
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        numbers.stream()
               .filter(n -> n > 25)
               .forEach(System.out::println);
        System.out.println();

        // 4️ forEach Method
        System.out.println("4. forEach Method:");
        List<String> names = Arrays.asList("Rahul", "Amit", "Sneha");

        names.forEach(name -> System.out.println(name));
        System.out.println();

        // 5️ Method Reference
        System.out.println("5. Method Reference:");
        names.forEach(System.out::println);
        System.out.println();

        // 6️ Optional Class
        System.out.println("6. Optional Class:");
        Optional<String> name = Optional.ofNullable(null);
        System.out.println(name.orElse("Value not present"));
        System.out.println();

        // 7️ Default Method in Interface
        System.out.println("7. Default Method in Interface:");
        Java8FeaturesDemo obj = new Java8FeaturesDemo();
        obj.show();
    }
}