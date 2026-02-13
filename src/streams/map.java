package streams;

import java.util.*;

/*
 * ==========================================================
 * UC 2.2
 * Transform each element to double using map()
 * map() is INTERMEDIATE operation
 * ==========================================================
 */

public class map {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        numbers.stream()
                .map(num -> num * 2)
                .forEach(result ->
                        System.out.println("Doubled: " + result));
    }
}
