package com.interview.java8stream.general;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MergeSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        int[] t = Arrays.stream(arr1)
                .map(num -> num*num)
                .toArray();
        System.out.println(Arrays.toString(t));

        IntStream a = IntStream.range(1,4);

        Stream<Integer> rr = a.boxed();

        mergeSortedArraysUsingStream(arr1, arr2);
        mergeSortedArraysUsingWithoutStream(arr1, arr2);

    }

    private static void mergeSortedArraysUsingStream(int[] arr1, int[] arr2) {
        System.out.println("Using stream API");
        int[] res = IntStream.concat(Arrays.stream(arr1),Arrays.stream(arr2))
                .sorted()
                .toArray();
        System.out.println(Arrays.toString(res));
    }

    private static void mergeSortedArraysUsingWithoutStream(int[] arr1, int[] arr2) {
        int arr1Length = arr1.length;
        int arr2Length = arr2.length;

        int[] resArr = new int[arr1Length + arr2Length];
        int i=0;
        int j=0;
        int k=0;

        while(i < arr1Length && j < arr2Length) {
            if(arr1[i] < arr2[j]) {
                resArr[k++] = arr1[i++];
            } else {
                resArr[k++] = arr2[j++];
            }
        }

        while(i<arr1Length) {
            resArr[k++] = arr1[i++];
        }

        while (j<arr2Length) {
            resArr[k++] = arr2[j++];
        }
        System.out.println("Merged Sorted arr =>  " + Arrays.toString(resArr));

    }
}
