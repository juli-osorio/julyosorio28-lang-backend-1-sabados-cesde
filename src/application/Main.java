package application;

import java.util.ArrayList;
import java.util.List;

public class Main {
    final static int CURRENT_YEAR = 2026;

     public static void main(String[] args) {

         final String GREETING_MESSAGE = "Saludo, estudiantes de Java!";

         String[] nameStudents = {"Juan", "Maria", "Pedro", "Ana", "Luis"};
         int[] ageStudents = { 2000, 1993, 1994, 1995, 2001 };

         List<int[]> ageStudentsList = new ArrayList<>();

     }

     static void showMessage(String message) {
         System.out.println(message);
     }

     static int calculateAge(int birthYear) {
         return CURRENT_YEAR - birthYear;
     }


}
