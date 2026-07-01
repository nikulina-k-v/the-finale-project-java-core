package ru.system.student.util;

import ru.system.student.database.DataBase;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;

import java.util.Scanner;

public class UiUtils {

    public static String getStringValue(Scanner scanner, String message) {
        String value;
        do {
            System.out.println(message);
            value = scanner.nextLine();
        } while (value.isEmpty());

        return value;
    }

    public static String getStringValue(Scanner scanner, String message, String pattern) {
        String value;
        boolean isValid = false;
        do {
            System.out.println(message);
            value = scanner.nextLine();
            if (value.matches(pattern)) {
                isValid = true;
            } else {
                System.out.println("Некорректный формат!");
            }
        } while (value.isEmpty() || !isValid);

        return value;
    }

    public static String selectFaculty(Scanner scanner) {
        System.out.println("Выберите факультет");
        String faculty = "";
        int facultyNumber;
        for (int i = 0; i < DataBase.FACULTIES.size(); i++) {
            System.out.println(i + 1 + ". " + DataBase.FACULTIES.get(i).getName());
        }
        do {
            facultyNumber = scanner.nextInt() - 1;
            //fix for \n
            scanner.nextLine();
            if (facultyNumber < DataBase.FACULTIES.size()) {
                faculty = DataBase.FACULTIES.get(facultyNumber).getName();
            } else {
                System.out.println("Выберите значе3" +
                        "ние из списка!");
            }
        } while (faculty.isEmpty());

        return faculty;
    }

    public static String formatStudentFullInfo(Passport passport, Student student) {
        return "Имя: " + passport.getName() + "\n"
                + "Фамилия: " + passport.getLastName() + "\n"
                + "Серия паспорта: " + passport.getSeria() + "\n"
                + "Номер паспорта: " + passport.getNumber() + "\n"
                + "Дата рождения: " + passport.getBirthDate() + "\n"
                + "Место рождения: " + passport.getBirthPlace() + "\n"
                + "Адрес: " + student.getAddress() + "\n"
                + "Телефон: " + student.getPhoneNumber() + "\n"
                + "E-mail: " + student.getEMail() + "\n"
                + "Факультет: " + student.getFaculty().getName() + "\n";
    }

    public static boolean getYesOrNo(String message) {
        Scanner scanner = new Scanner(System.in);
        int response;

        do {
            System.out.println(message);
            System.out.println("1. Да");
            System.out.println("2. Нет");

            response = scanner.nextInt();
        } while (response != 1 && response != 2);

        return response == 1;
    }
}