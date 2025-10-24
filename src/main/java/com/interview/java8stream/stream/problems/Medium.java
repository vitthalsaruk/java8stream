package com.interview.java8stream.stream.problems;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Medium {
    public static void main(String...args) {
        List<Employee> employeeList = Arrays.asList(new Employee(8,"Aaa",100),new Employee(7,"Ccc",600),
                new Employee(1,"Bbb",200),new Employee(2,"Ddd", 300),new Employee(3,"Fff", 100),
                new Employee(4,"Ggg",200),new Employee(9,"Bbb",800),
                new Employee(6,"Hhh",500),new Employee(5,"Iii",400));
//        1. **Find the second-highest salary from a list of Employees using Stream.**
        Optional<Integer> res1 = employeeList.stream()
                .map(Employee::getSalary) //using method reference. we can use lambda also like map(e -> e.getSalary())
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        res1.ifPresent(res -> System.out.println("2nd highest sal: "+res));
        
        //1.1 **Find the second-highest salaried employees from a list of Employees using Stream.**

        List<Employee> secondHighestSalEmp = null;
        if(res1.isPresent())
            secondHighestSalEmp = employeeList.stream().filter(emp -> emp.getSalary() == res1.get()).toList();
        System.out.println(secondHighestSalEmp);

        //1.2 Sum of salary of all employee
        int totalSalary = employeeList.stream().mapToInt(Employee::getSalary).sum();
        System.out.println("Total Salary : "+totalSalary);

//        2. **Count frequency of each character in a string using Stream.**
        //Method 1
        String input = "banana";
        Map<Character, Long> resMap1 = input.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(resMap1);

        //Method 2
        Map<Character, Integer> resMap2 = input.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.toMap(c -> c,c -> 1,Integer::sum));
        System.out.println(resMap2);

//        3. **Reverse a list of strings using Stream API (without using Collections.reverse).**
        List<String> strList = Arrays.asList("Vitthal","Priya","Veer","Ganesh");
        // Method 1: using stream


        // Method 2: using Collections.reverse
        List<String> revList = new ArrayList<>(strList);
        Collections.reverse(revList);
        System.out.println("RevList using Collections.reverse : "+revList);

        //Method 3: using java 21
        List<String> revList1 = strList.reversed();
        System.out.println("RevList : "+revList1);

//        4. **Flatten a list of lists into a single list using flatMap.**
        List<List<String>> lists = Arrays.asList(
                Arrays.asList("s1","s2","s3"),
                Arrays.asList("s4","s5","s6"),
                Arrays.asList("s7","s8","s9")
                );

        List<String> res2 = lists.stream().flatMap(list -> list.stream()).toList();
        System.out.println("res2 => "+res2);

//        5. **Find the first non-repeated character in a string using Stream.**
        String str = "swiss";
        Map<Character, Integer> resMap = str.chars().mapToObj(c->(char)c)
                .collect(Collectors.toMap(c->c,c->1, Integer::sum));

        System.out.println("Mapppp => "+resMap);

        Character c = resMap.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println("First non-repitative char[key] : " +c);
//        6. **Convert a list of words into a map where key = word length, value = list of words.**
//        7. **Sort a map by its values using Stream.**

        //8. Find list of employees whose salary is more that 20K
        List<Employee> res = employeeList.stream().filter(emp -> emp.getSalary()>20000).toList();
        System.out.println(res);

        //9. Sort the employee list by name using stream API
        List<Employee> empListSortedByName = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .toList();
        System.out.println("empListSortedByName : "+empListSortedByName);

        //10.convert list of list into single list using stream api
        List<List<String>> listOfLists = List.of(
                List.of("Apple", "Banana"),
                List.of("Cherry", "Date"),
                List.of("Elderberry"),
                List.of("Date")
        );

        List<String> singleList = listOfLists.stream()
                .flatMap(Collection::stream) //.flatMap(list -> list.stream())  can be used
                .toList();
        singleList.forEach(System.out::println);

        //10.1 Get the length for all the list items
        Map<String,Integer> stringIntegerMap = listOfLists.stream()
                .flatMap(Collection::stream)
                .collect(Collectors
                        .toMap(stri -> stri, String::length,
                                (str1,str2) -> str1));
        stringIntegerMap.forEach((k,v) -> System.out.println(k + " : " + v));

        //11. Get name wise [we can do department wise also] total salary and sorted by department name
        Map<String, Integer> nameWiseTotalSal = employeeList.stream()
                        .collect(Collectors.toMap(Employee::getName,
                                Employee::getSalary,
                                Integer::sum,
                                TreeMap::new));

        System.out.println(nameWiseTotalSal);


        Integer [] intArr = {10,10,1,2,3,3,4,4,4,5,6,7,8,9};
        Stream<Integer> integerStream = Arrays.stream(intArr).distinct().sorted(Comparator.reverseOrder());
        integerStream.forEach(System.out::println);

        List<Integer> list = Arrays.asList(1,2,3,4,5);
        System.out.println("sdf");
        list.stream().filter(n -> n%2 == 0).peek(System.out::println);

    }
}

