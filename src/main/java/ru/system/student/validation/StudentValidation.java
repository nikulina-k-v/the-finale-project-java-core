package ru.system.student.validation;

public class StudentValidation {

    public static String validateSeria(String seria) {
        if (seria.length() != 4) {
            return "Серия паспорта не может быть больше или меньше 4 цифр! " +
                    "Введите корректное значение!";
        }
        return null;
    }

    public static String validateNumber(String number) {
        if (number.length() != 6) {
            return "Номер паспорта не может быть больше или меньше 6 цифр! " +
                    "Введите корректное значение!";
        }
        return null;
    }
}