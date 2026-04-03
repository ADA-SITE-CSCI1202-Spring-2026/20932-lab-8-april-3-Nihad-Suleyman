import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
public class Grades {
    public static void main(String[] args) {
        Map<String, Double> studentMap = new HashMap<>();
        studentMap.put("Alice", 3.8);
        studentMap.put("Bob", 3.5);
        studentMap.put("Charlie", 3.9);
        studentMap.put("Diana", 3.9);
        studentMap.put("Ethan", 3.2);

        double max = -1.0;
        List<String> topStudents = new ArrayList<>();

        for (Map.Entry<String, Double> entry : studentMap.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                topStudents.clear();
                topStudents.add(entry.getKey());
            } else if (entry.getValue() == max) {  
                topStudents.add(entry.getKey());
            }
        }
        System.out.println("Student(s) with highest GPA (" + max + "): " + topStudents);

        double sum = 0;
        for (double gpa : studentMap.values()) {
            sum += gpa;
        }
        double aver = sum / studentMap.size();
        System.out.printf("Average GPA: %.2f%n", aver);
        int cnt = 0;
        for (double gpa : studentMap.values()) {
            if (gpa < aver) {
                cnt++;
            }
        }
        System.out.println("Number of students with GPA below average: " + cnt);
    }
}