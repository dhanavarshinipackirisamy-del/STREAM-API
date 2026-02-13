package streams;

import java.util.*;
import java.util.stream.Collectors;

/*
 * ==========================================================
 * UC 2.3
 * Store transformed values into new List
 * collect() is TERMINAL operation
 * ==========================================================
 */

public class collect {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        List<Integer> doubledList = numbers.stream()
                .map(num -> num * 2)
                .collect(Collectors.toList());

        System.out.println("Collected List: " + doubledList);
    }
}
