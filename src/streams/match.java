package streams;

import java.util.*;

/*
 * ==========================================================
 * UC 2.8
 * Check if all or any numbers are even
 * ==========================================================
 */

public class match {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(2,4,6,8);

        boolean allEven = numbers.stream()
                .allMatch(num -> num % 2 == 0);

        boolean anyEven = numbers.stream()
                .anyMatch(num -> num % 2 == 0);

        System.out.println("All Even? " + allEven);
        System.out.println("Any Even? " + anyEven);
    }
}
