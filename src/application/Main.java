package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

    final static int CURRENT_YEAR = 2026;
    static List<Integer> agesStudentList = new ArrayList<>();

    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Saludo, estudiantes de Java!";

        String[] nameStudents = {"Juan", "Maria", "Pedro", "Ana", "Luis"};
        int[] ageStudents = {2000, 1993, 1994, 1995, 2001};

        showMessage(GREETING_MESSAGE);
        listStudents(nameStudents, fillAgesList(ageStudents));
    }

    static void showMessage(String message) {
        System.out.println(message);
    }

    static int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    static List<Integer> fillAgesList(int[] birthYears) {
        for (int birthYear : birthYears) {
            int age = calculateAge(birthYear);
            agesStudentList.add(age);
        }
        return agesStudentList;
    }

    static void listStudents(String[] nameStudents, List<Integer> ageStudents) {
        System.out.println("Lista de estudiantes:");
        for (int i = 0; i < nameStudents.length; i++) {
            System.out.println(nameStudents[i] + " - Edad: " + ageStudents.get(i));
        }
    }
}