package streams;

import java.util.Arrays;
import java.util.List;

/*
 * ==========================================================
 * UC 2.1
 * Create Stream and iterate using forEach()
 * Terminal Operation
 * ==========================================================
 */

public class ForEach {

    public static void main(String[] args) {

        /*
         * Step 1: Create Source Collection
         */
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        /*
         * Step 2: Convert collection to Stream
         * Step 3: Terminal operation - forEach()
         */
        numbers.stream()
                .forEach(num -> {
                    System.out.println("Number: " + num);
                });
    }
}

