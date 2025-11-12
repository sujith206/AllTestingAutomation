package org.example.day1practise;


import java.io.BufferedReader;
import java.io.FileReader;

public class EmployeeRecords {
    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(new FileReader("/src/main/resources/employeeDetails.txt"))){

        } catch (Exception e) {
        }
    }
}
