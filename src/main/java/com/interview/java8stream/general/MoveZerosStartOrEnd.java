package com.interview.java8stream.general;

public class MoveZerosStartOrEnd {
    public static void main(String[] args) {
        int [] arr = {0,2,9,5,7,0,3,0};

        moveZerosAtEnd(arr);

        moveZerosAtStart(arr);


    }

    private static void moveZerosAtStart(int[] arr) {
        int count;
        System.out.println("All zero's at begining ");
        count = arr.length-1;
        for(int i = arr.length -1; i >= 0; i--) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;
                count--;
            }
        }
        for (int j : arr) System.out.println(j);
    }

    private static void moveZerosAtEnd(int[] arr) {
        System.out.println("All zero's at end");
        int count = 0;
        for(int i = 0; i < arr.length; i++) {
            if( arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;
                count++;
            }
        }
        for (int j : arr) System.out.println(j);
    }
}
