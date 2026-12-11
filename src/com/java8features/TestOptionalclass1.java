package com.java8features;
import java.util.Optional;
public class TestOptionalclass1 {

	public static void main(String[] args) {

        // 1. of()
        Optional<String> name1 = Optional.of("Hema");
        System.out.println("of(): " + name1.get());

        // 2. ofNullable()
        Optional<String> name2 = Optional.ofNullable(null);
        System.out.println("ofNullable(): " + name2);

        // 3. empty()
        Optional<String> name3 = Optional.empty();
        System.out.println("empty(): " + name3);

        // 4. isPresent()
        System.out.println("isPresent(): " + name1.isPresent());

        // 5. isEmpty()
        System.out.println("isEmpty(): " + name3.isEmpty());

        // 6. get()
        System.out.println("get(): " + name1.get());

        // 7. orElse()
        System.out.println("orElse(): " +
                name2.orElse("Java"));

        // 8. orElseGet()
        System.out.println("orElseGet(): " +
                name2.orElseGet(() -> "Spring Boot"));

        // 9. orElseThrow()
        System.out.println("orElseThrow(): " +
                name1.orElseThrow());

        // 10. ifPresent()
        name1.ifPresent(value ->
                System.out.println("ifPresent(): " + value));

        // 11. filter()
        Optional<String> result = name1.filter(
                value -> value.length() > 3);

        System.out.println("filter(): " + result);

        // 12. map()
        Optional<Integer> length = name1.map(
                value -> value.length());

        System.out.println("map(): " + length.get());
    }

}
