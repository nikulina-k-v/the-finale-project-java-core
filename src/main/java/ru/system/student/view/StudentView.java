package ru.system.student.view;

import ru.system.student.controller.StudentController;
import ru.system.student.dto.DeleteStudenDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;

import java.time.LocalDate;
import java.util.Scanner;

import static ru.system.student.util.DateUtils.formatStringToDate;
import static ru.system.student.util.UiUtils.getStringValue;
import static ru.system.student.util.UiUtils.selectFaculty;

public class StudentView {

    private final static StudentController studentController = new StudentController();

    public static void runInterface() {
        System.out.println("-----------------------------------------------");
        System.out.println("1. Найти студента");
        System.out.println("2. Удалить студента");
        System.out.println("3. Добавить студента \n");
        System.out.println("Введите 0 чтобы закрыть приложение");
        System.out.println("-----------------------------------------------");

        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        try {
            choice = scanner.nextInt();
        } catch (NumberFormatException ex) {
            System.out.println("Введите корректные данные!");
            runInterface();
        }
        if (choice == 1) {
            String value = getStudent();
            System.out.println(value);
            runInterface();
        } else if (choice == 2) {
            boolean isDeleted = deleteStudent();
            if (isDeleted) {
                System.out.println("Студент успешно удален!");
                runInterface();
            } else {
                System.out.println("Ошибка при удалении студента!");
                System.out.println("Перепроверьте данные!");
                runInterface();
            }
        } else if (choice == 3) {
            boolean isSaved = saveStudent();
            if (isSaved) {
                System.out.println("Студент успешно создан!");
                runInterface();
            } else {
                System.out.println("Студент не был записан в базу.");
                runInterface();
            }
        } else if (choice == 0) {
            System.out.println("Приложение закрыто.");
        } else {
            System.out.println("Введите корректные данные!");
            runInterface();
        }
    }

    private static boolean saveStudent() {
        Scanner scanner = new Scanner(System.in);

        String seria = getStringValue(scanner, "Введите серию паспорта (4 цифры): ", "\\d{4}");
        String number = getStringValue(scanner, "Введите номер паспорта (6 цифр): ", "\\d{6}");
        String address = getStringValue(scanner, "Введите адрес: ");
        String name = getStringValue(scanner,
                "Введите имя: ",
                "^[A-Za-zА-Яа-яЁё]+$");
        String lastName = getStringValue(scanner,
                "Введите фамилию: ",
                "^[A-Za-zА-Яа-яЁё]+$");
        String birthDate = getStringValue(scanner,
                "Введите дату рождения в формате гггг-ММ-дд:",
                "^(19|20)\\d{2}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$");
        LocalDate birthDateFormated = formatStringToDate(birthDate);
        String birthPlace = getStringValue(scanner, "Введите место рождения: ");
        String faculty = selectFaculty(scanner);
        String numberPhone = getStringValue(scanner,
                "Введите номер телефона: ",
                "^(?:\\+7|8)?[\\s\\-(]?\\d{3}[\\s\\-)]?\\d{3}[\\s\\-]?\\d{2}[\\s\\-]?\\d{2}$");
        String eMail = getStringValue(scanner,
                "Введите электронную почту: ",
                "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

        SaveStudentDTO saveStudentDTO = new SaveStudentDTO(name, lastName, seria,
                number, birthDateFormated, birthPlace, faculty, numberPhone, eMail, address);
        return studentController.saveStudent(saveStudentDTO);
    }

    private static boolean deleteStudent() {
        Scanner scanner = new Scanner(System.in);
        String seria = getStringValue(scanner, "Введите серию паспорта (4 цифры): ", "\\d{4}");
        String number = getStringValue(scanner, "Введите номер паспорта (6 цифр): ", "\\d{6}");
        DeleteStudenDTO deleteStudenDTO = new DeleteStudenDTO(seria, number);
        return studentController.deleteStudent(deleteStudenDTO);
    }

    private static String getStudent() {
        Scanner scanner = new Scanner(System.in);
        String seria = getStringValue(scanner, "Введите серию паспорта (4 цифры): ", "\\d{4}");
        String number = getStringValue(scanner, "Введите номер паспорта (6 цифр): ", "\\d{6}");
        GetStudentDTO getStudentDTO = new GetStudentDTO(seria, number);
        return studentController.getStudent(getStudentDTO);
    }
}