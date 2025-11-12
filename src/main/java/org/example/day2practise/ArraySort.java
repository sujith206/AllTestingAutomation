package org.example.day2practise;

import java.util.Arrays;

public class ArraySort {
    // sort an Array if integers in ascending order
    public static void main(String[] args) {
        int[] array1 = {10,5,34,4,23,24,65,23,75,13,2,983};
        Arrays.sort(array1);
        for(int value: array1){
            System.out.println("Array Values:"+value);
        }
    }

}
