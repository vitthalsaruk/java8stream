package com.interview.java8stream.general;

import com.interview.java8stream.stream.problems.Employee;

import javax.sound.midi.Soundbank;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practice {
    public static void main(String[] args) {
        String s = "Banana";
        Map<Character,Integer> res1 =  s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.toMap(
                        c -> c, c -> 1, Integer::sum
                ));

        System.out.println(res1);

        List<Integer> integerList = Arrays.asList(20,1,2,3,4,6,3,5,7,8,30,10);

        Optional<Integer> res = integerList.stream()
                .max(Comparator.naturalOrder());
        res.ifPresent(System.out::println);
        //sum of even numbers
        int sumOfEvenNum = integerList.stream()
                .filter(num -> num % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum of even numbers : "+sumOfEvenNum);

        Optional<Integer> temp = integerList.stream()
                .filter(num -> num % 2 == 0)
                .reduce(Integer::min);
        System.out.println("Max : "+temp);

        int i = integerList.stream().mapToInt(Integer::intValue).sum();

        String str = "Banana";
        Map<Character, Integer> m = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.toMap(
                        c -> c,
                        c -> 1,
                        Integer::sum //merge function
                ));

        var vv = str.chars().mapToObj(c -> (char)c)
                        .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        System.out.println("VV  " + vv.getClass() + "  " + vv);


        System.out.println(m);


        Stream<Integer> n = integerList.stream()
                .peek(num -> System.out.println("Normal Numbers :" + num))
                .filter(num -> num >= 3)
                .peek(num -> System.out.println("After Filter :" + num))
                .sorted(Comparator.reverseOrder())
                .peek(num -> System.out.println("After sort ------------ "+num));
        List<Integer> rr = n.toList();

        Stream<Integer> v = integerList.stream().filter(num -> num%2 == 0);
        v.forEach(e -> System.out.println(e.intValue()));

        List<Employee> employeeList = Arrays.asList(new Employee(8,"Aaa",100),new Employee(7,"Ccc",600),
                new Employee(1,"Bbb",200),new Employee(2,"Ddd", 300),new Employee(3,"Fff", 100),
                new Employee(4,"Ggg",200),
                new Employee(6,"Hhh",500),new Employee(5,"Iii",400));
        long count = employeeList.stream().filter((Employee emp) -> emp.getSalary() > 300).count();
        System.out.println(employeeList);

        // Sort employee list by id
        List<Employee> employees = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getId))
                .toList();
        System.out.println(employees);


        //System.out.println(count);
    }
}
