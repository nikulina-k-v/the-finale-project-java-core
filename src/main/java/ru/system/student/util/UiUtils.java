package ru.system.student.util;

import ru.system.student.database.DataBase;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;
import ru.system.student.view.InputField;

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

    public static String getStringValue(Scanner scanner, InputField field) {
        String value;
        boolean isValid = false;
        do {
            System.out.println(field.getFieldMessage());
            value = scanner.nextLine();
            if (value.matches(field.getFieldPattern())) {
                isValid = true;
            } else {
                System.out.println(field.getFieldErrorMessage());
            }
        } while (value.isEmpty() || !isValid);

        return value;
    }

    public static String selectFaculty(Scanner scanner) {
        System.out.println("Выберите факультет");
        String faculty = "";
        int facultyNumber;
        for (int i = 0; i < DataBase.FACULTIES.size(); i++) {
            System.out.println(i + 1 + ". " + DataBase.FACULTIES.get(i).name());
        }
        do {
            facultyNumber = scanner.nextInt() - 1;
            //fix for \n
            scanner.nextLine();
            if (facultyNumber < DataBase.FACULTIES.size()) {
                faculty = DataBase.FACULTIES.get(facultyNumber).name();
            } else {
                System.out.println("Выберите значение из списка!");
            }
        } while (faculty.isEmpty());

        return faculty;
    }

    public static String formatStudentFullInfo(Passport passport, Student student) {
        return "Имя: " + passport.name() + "\n"
                + "Фамилия: " + passport.lastName() + "\n"
                + "Серия паспорта: " + passport.seria() + "\n"
                + "Номер паспорта: " + passport.number() + "\n"
                + "Дата рождения: " + passport.birthDate() + "\n"
                + "Место рождения: " + passport.birthPlace() + "\n"
                + "Адрес: " + student.address() + "\n"
                + "Телефон: " + student.phoneNumber() + "\n"
                + "E-mail: " + student.eMail() + "\n"
                + "Факультет: " + student.faculty().name() + "\n";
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