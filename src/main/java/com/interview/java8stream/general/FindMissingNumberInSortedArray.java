package com.interview.java8stream.general;

import java.util.Arrays;

public class FindMissingNumberInSortedArray {
    public static void main(String[] args) {
        int [] arr = {1,2,3,5,6,7,8};
        int n = arr[arr.length - 1];
        int misssingNumber = ((n*n)+n)/2 - Arrays.stream(arr).sum();
        System.out.println(misssingNumber);
    }
}
