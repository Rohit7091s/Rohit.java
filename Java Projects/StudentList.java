package Java_Program;

import java.util.*;

public class StudentList {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        // Add elements
        students.add("Rohit");
        students.add("Rawheet");
        students.add("Rowheet");

        // Remove student
        students.remove("Rawheet");

        // Display
        System.out.println(students);
    }
}