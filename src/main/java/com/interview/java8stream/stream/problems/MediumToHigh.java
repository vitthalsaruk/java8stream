package com.interview.java8stream.stream.problems;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MediumToHigh {
    public static void main(String...arg) {
//        1. **Group employees by department and then find the highest paid employee in each department.**
        List<Employee1> employees = List.of(
                new Employee1("Alice", "IT", 80000),
                new Employee1("Bob", "HR", 65000),
                new Employee1("Charlie", "IT", 95000),
                new Employee1("David", "Finance", 70000),
                new Employee1("Eve", "HR", 72000),
                new Employee1("Frank", "Finance", 85000)
        );

        Map<String, Employee1> highestPaidEmp = employees.stream()
                .collect(Collectors.toMap(
                        Employee1::getDept,
                        e -> e,
                        (e1,e2) -> e1.getSal() >= e2.getSal() ? e1 :e2));

        highestPaidEmp.forEach((key,val) -> System.out.println(key +" : "+ val));

        // 1.1 Group employees by department and calculate total salary per department.
        Map<String, Double> deptWiseTotalSar = employees.stream()
                .collect(Collectors.toMap(
                        Employee1::getDept,
                        Employee1::getSal,
                        Double::sum));

        System.out.println("deptWiseTotalSar : " + deptWiseTotalSar);

//                2. **Find the top 3 repeated elements in a list using Stream.**
//                3. **Given a sentence, find the word with maximum frequency.**
//                4. **Find the longest string in a list using Stream API.**
//                5. **Partition a list of numbers into prime and non-prime lists using Stream.**
//                6. **Check if two strings are anagrams using Stream.**
//        7. **Implement custom collector to join strings with prefix, suffix, and delimiter.**
        //8. Program to return the string and its size from list
        List<String> stringList = Arrays.asList("Testing","Math","English","Subject", "Testing");
        Map<String, Integer> strWithLen = stringList.stream()
                .collect(Collectors.toMap(str -> str,
                        String::length,
                        (len1, len2) -> len1)); // Ignores the duplicate
        System.out.println(strWithLen);

        //8.1 Program to return the string and its size from list (Don't ignore duplicate)
        List<Map.Entry<String, Integer>> strWithLenDuplicate = stringList
                .stream()
                .map(str -> Map.entry(str,str.length()))
                .toList();
        strWithLenDuplicate.forEach(e -> System.out.print(e.getKey()+" : "+e.getValue()));
        System.out.println(strWithLenDuplicate);



    }
}

@Data
@AllArgsConstructor
class Employee1 {
    private String name;
    private String dept;
    private double sal;
}
