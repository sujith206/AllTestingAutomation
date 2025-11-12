package org.example.Practise;

public class largestElement {
    public static void main(String[] args) {

        int[] array1 = {10, 4, 5, 15, 25};
        int max= array1[0];
        for (int j = 1; j < array1.length; j++) {
            if(array1[j]>max){
                max = array1[j];

            }

        }
        System.out.println("Maximum value:"+max);
    }
}
