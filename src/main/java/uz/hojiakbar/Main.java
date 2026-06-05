package uz.hojiakbar;

import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {


/*        int[] arr = {1, 2, 3, 4, 5, 6,7 };

        Predicate<Integer> predicate1 = (Integer num) -> {
            return num % 2 == 0;
        };
        System.out.println( test(arr, predicate1));

        ///

        Predicate<Integer> predicate2 = (Integer num) -> {
            return num % 2 != 0;
        };
        System.out.println( test(arr, predicate2));*/

        Function<Integer, String> function = (Integer num) -> {
             return (num % 2 == 0 )?"even" : "odd";
         };

         System.out.println(function.apply(5));
         System.out.println(function.apply(6));



    }


    public static int test(int[] array, Predicate<Integer> predicate) {
        int sum = 0;
        for (var i : array) {
            if (predicate.test(i)) {
                sum += i;
            }
        }
        return sum;
    }
}

