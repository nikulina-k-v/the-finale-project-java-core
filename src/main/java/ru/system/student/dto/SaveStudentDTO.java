package ru.system.student.dto;

import java.time.LocalDate;

public record SaveStudentDTO(
        String name,
        String lastName,
        String seria,
        String number,
        LocalDate birthDate,
        String birthPlace,
        String facultyName,
        String phoneNumber,
        String eMail,
        String address
) {
}
