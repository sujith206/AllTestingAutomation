package org.example.day5practise;

import java.util.*;

public class EmailManager {
    public static void main(String[] args) {
        Set<String> emailSet = new HashSet<>();

        emailSet.add("charlie@example.com");
        emailSet.add("alice@example.com");
        emailSet.add("bob@example.com");
        emailSet.add("alice@example.com");
        
        List<String> emailList = new ArrayList<>(emailSet);
        Collections.sort(emailList);
        
        System.out.println("Sorted Email List:");
        for (String email : emailList) {
            System.out.println(email);
        }
    }
}