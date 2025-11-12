package org.example.day5practise;
import java.util.*;

public class StudentScoreManager {
    public static void main(String[] args) {
        Map<String,Integer> studentData = new HashMap<String,Integer>();
        studentData.put("Sujith",75);
        studentData.put("Sai",85);
        studentData.put("Ganesh",90);
        studentData.put("Shiva",60);

        int highestScore = Collections.max(studentData.values());
        int lowestScore  = Collections.min(studentData.values());

        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score: " + lowestScore);


        List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(studentData.entrySet());
        sortedList.sort(Map.Entry.comparingByValue());

        System.out.println("\nStudents sorted by scores:");
        for (Map.Entry<String, Integer> entry : sortedList) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

}
}
