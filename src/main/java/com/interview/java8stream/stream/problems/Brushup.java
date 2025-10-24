package com.interview.java8stream.stream.problems;

import javax.sound.midi.Soundbank;
import java.util.*;
import java.util.stream.Collectors;

public class Brushup {
    public static void main(String... args) {
        //      1. Filter all even numbers from a list.
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6,7,8,9);
        List<Integer> evenNumberList = integerList.stream()
                .filter(num -> num%2 == 0)
                .toList();
        System.out.println(evenNumberList);

        //      2. Filter all strings that start with the letter "A".
        List<String> stringList = Arrays.asList("Avinash", "Balu", "Chetan","Anand","Vijay","Amol");
        List<String> stringListStartsWithA = stringList.stream()
                .filter(str -> str.startsWith("A"))
                .toList();
        System.out.println(stringListStartsWithA);

        //      3. Convert a list of strings to uppercase.
        List<String> stringList2 = Arrays.asList("Avinash", "Balu", "Chetan","Anand","Vijay","Amol");
        List<String> listInUpperCase = stringList2.stream()
                .map(str -> str.toUpperCase())
                .toList();
        System.out.println(listInUpperCase);

        //      4. Convert a list of strings to their lengths.
        List<String> stringList3 = Arrays.asList("Avinash", "Balu", "Chetan","Anand","Vijay","Amol");
        List<Integer> listToLength = stringList3.stream()
                .map(str -> str.length())
                .toList();
        System.out.println(listToLength);

        //      5. Find the sum of all numbers in a list.
        List<Integer> integerList1 = Arrays.asList(1,2,3,4,5,6,7,8,9);
        int sum = integerList1.stream()
                .mapToInt(num ->  num)    //Alternative way : mapToInt(Integer::intValue);
                .sum();
        System.out.println("Sum -> "+sum);

        //      6. Find the maximum number in a list.
        List<Integer> integerList3 = Arrays.asList(1,2,3,4,5);
        OptionalInt maxNum = integerList3.stream()
                .mapToInt(Integer::intValue)
                .max();
        maxNum.ifPresent(System.out::println);

        //      7. Find the minimum number in a list.
        List<Integer> integerList4 = Arrays.asList(8,1,2,3,4,5,10,7);
        //Method 1
        OptionalInt minNum = integerList4.stream()
                .mapToInt(Integer::intValue)
                .min();
        minNum.ifPresent(System.out::println);

        //Method 2
        Optional<Integer> minNum1 = integerList4.stream()
                .min(Integer::compareTo);
        minNum1.ifPresent(System.out::println);

        //Method 3
        Optional<Integer> minNum2 = integerList4.stream()
                .reduce((num1,num2) -> num1 < num2 ? num1 : num2);
        System.out.println("Min number by reduce = " + minNum2.get());

        //      8. Remove duplicates from a list.
        List<Integer> integerList5 = Arrays.asList(1,2,3,4,5);
        List<Integer> uniqueNums = integerList5.stream()
                .distinct()
                .toList();
        System.out.println(uniqueNums);
        //      9. Sort a list of integers in ascending order.
        List<Integer> integerList6 = Arrays.asList(1,2,3,4,5,77,33,99,88);
        List<Integer> ascOrder = integerList6.stream().sorted().toList();
        System.out.println(ascOrder);

        //      9.1 Sort a list of integers in descending order.
        List<Integer> integerList10 = Arrays.asList(1,2,3,44,5,77,33,99,88);
        List<Integer> descOrder1 = integerList10.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Descending order = "+ descOrder1);

        //      10. Sort a list of strings in descending order.
        List<String> stringList4 = Arrays.asList("Vitthal","Shlok","Veer","Ovee","Yellow");
        List<String> descOrder = stringList4.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(descOrder);

//        11. Count how many strings have length greater than 5.
        List<String> stringList5 = Arrays.asList("Vitthal","Shlok","Veer","Ovee","Yellow");
        List<String> stringsWithLength5andMore = stringList5.stream().filter(str -> str.length() > 5).toList();
        System.out.println(stringsWithLength5andMore);
        System.out.println("Count : "+stringsWithLength5andMore.size());
//        12. Count how many numbers are greater than 50.
        List<Integer> integerList7 = Arrays.asList(1,2,3,4,5,77,33,99,88);
        long count = integerList7.stream().filter(num -> num >50).count();
        System.out.println(count);
//        13. Collect the first 5 elements from a list.
        List<Integer> integerList8 = Arrays.asList(1,2,3,4);
        List<Integer> res = integerList8.stream()
                .skip(2)
                .limit(5).toList();
        System.out.println("Skip 2 next 5 = "+res);
        res = integerList8.stream().skip(Math.max(0,(integerList8.size()-5))).toList();
        System.out.println("Last 5 : "+res);
//        14. Skip the first 3 elements from a list.
        List<Integer> integerList9 = Arrays.asList(1,2,3,4,5,77,33,99,88);
        List<Integer> skipedFirst3 = integerList9.stream().skip(3).toList();
        System.out.println(skipedFirst3);
//        15. Join a list of strings into a single string separated by commas.
        //Method 1
        List<String> stringList6 = Arrays.asList("Vitthal","Shlok","Veer","Ovee","Yellow");
        String res3 = stringList6.stream()
                .collect(Collectors.joining(", "));
        System.out.println(res3);

        //Method 2
        Optional<String> res4 = stringList6.stream()
                .reduce((str1,str2) -> str1 +", "+ str2);
        res4.ifPresent(System.out::println);


        List<String> sortedList = stringList6.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("Sorted list in reverse order : " + sortedList);

    }

}
