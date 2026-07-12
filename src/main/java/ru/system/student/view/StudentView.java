package ru.system.student.view;

import ru.system.student.controller.StudentController;
import ru.system.student.dto.DeleteStudentDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;

import java.time.LocalDate;
import java.util.InputMismatchException;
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
        } catch (InputMismatchException ex) {
            System.out.println("Введите корректные данные!");
            runInterface();
            return;
        }

        switch (choice) {
            case 1:
                handleFindStudent();
                break;
            case 2:
                handleDeleteStudent();
                break;
            case 3:
                handleAddStudent();
                break;
            case 0:
                return;
            default:
                System.out.println("Введите корректные данные!");
                runInterface();
        }
    }

    private static void handleFindStudent() {
        String value = getStudent();
        System.out.println(value);
        runInterface();
    }

    private static void handleDeleteStudent() {
        boolean isDeleted = deleteStudent();
        if (isDeleted) {
            System.out.println("Студент успешно удален!");
        } else {
            System.out.println("Ошибка при удалении студента!");
            System.out.println("Перепроверьте данные!");
        }
        runInterface();
    }

    private static void handleAddStudent() {
        boolean isSaved = saveStudent();
        if (isSaved) {
            System.out.println("Студент успешно создан!");
        } else {
            System.out.println("Студент не был записан в базу.");
        }
        runInterface();
    }

    private static boolean saveStudent() {
        Scanner scanner = new Scanner(System.in);

        String seria = getStringValue(scanner, InputField.SERIA);
        String number = getStringValue(scanner, InputField.NUMBER);
        String address = getStringValue(scanner, InputField.ADDRESS);
        String name = getStringValue(scanner, InputField.NAME);
        String lastName = getStringValue(scanner, InputField.LAST_NAME);
        String birthDate = getStringValue(scanner, InputField.BIRTH_DATE);
        LocalDate birthDateFormated = formatStringToDate(birthDate);
        String birthPlace = getStringValue(scanner, InputField.BIRTH_PLACE);
        String faculty = selectFaculty(scanner);
        String phoneNumber = getStringValue(scanner, InputField.PHONE_NUMBER);
        String eMail = getStringValue(scanner, InputField.EMAIL);

        SaveStudentDTO saveStudentDTO = new SaveStudentDTO(name, lastName, seria,
                number, birthDateFormated, birthPlace, faculty, phoneNumber, eMail, address);
        return studentController.saveStudent(saveStudentDTO);
    }

    private static boolean deleteStudent() {
        Scanner scanner = new Scanner(System.in);
        String seria = getStringValue(scanner, InputField.SERIA);
        String number = getStringValue(scanner, InputField.NUMBER);
        DeleteStudentDTO deleteStudenDTO = new DeleteStudentDTO(seria, number);
        return studentController.deleteStudent(deleteStudenDTO);
    }

    private static String getStudent() {
        Scanner scanner = new Scanner(System.in);
        String seria = getStringValue(scanner, InputField.SERIA);
        String number = getStringValue(scanner, InputField.NUMBER);
        GetStudentDTO getStudentDTO = new GetStudentDTO(seria, number);
        return studentController.getStudent(getStudentDTO);
    }
}