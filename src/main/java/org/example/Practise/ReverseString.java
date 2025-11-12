package org.example.Practise;

import org.testng.annotations.Test;

import java.io.BufferedReader;

public class ReverseString {
    String inputValue = "Sujith";
    String reverseValue ="";

    @Test
    public void reverseUsingGenericMethod() {
        for (int i = inputValue.length() - 1; i >= 0; i--) {
            reverseValue = reverseValue + inputValue.charAt(i);
        }
        System.out.println("Reverse Value:" + reverseValue);
    }

    @Test
    public  void usingStringBuffer(){
        StringBuffer bd = new StringBuffer(inputValue);
        String reverseValue = bd.reverse().toString();
        System.out.println("ReveredString: "+reverseValue);
    }
}
