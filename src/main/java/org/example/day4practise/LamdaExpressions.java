package org.example.day4practise;
import java.util.*;

public class LamdaExpressions {
    public static void main(String[] args){
        List<String> names = new ArrayList<>();
        names.add("Sujith");
        names.add("Shiva");
        names.add("Ram");
        names.add("Ganesh");
        names.forEach(name -> System.out.println(name));
    }
}