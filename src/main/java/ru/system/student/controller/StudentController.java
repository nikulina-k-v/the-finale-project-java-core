package ru.system.student.controller;

import ru.system.student.dto.DeleteStudenDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
import ru.system.student.service.StudentService;
import ru.system.student.service.impl.StudentServiceImpl;

import static ru.system.student.validation.StudentValidation.validateNumber;
import static ru.system.student.validation.StudentValidation.validateSeria;

public class StudentController {

    StudentService studentService = new StudentServiceImpl();

    public String getStudent(GetStudentDTO studentDTO) {
        String validationSeriaMessage = validateSeria(studentDTO.getSeria());
        String validationNumberMessage = validateNumber(studentDTO.getNumber());

        if (validationSeriaMessage == null && validationNumberMessage == null) {
            return studentService.getStudent(studentDTO.getSeria(), studentDTO.getNumber());
        }
        if (validationSeriaMessage != null && validationNumberMessage != null) {
            return validationSeriaMessage + "\n\n" + validationNumberMessage;
        }

        return validationSeriaMessage != null ? validationSeriaMessage : validationNumberMessage;
    }

    public boolean deleteStudent(DeleteStudenDTO studentDTO) {
        if (studentDTO.getSeria().length() != 4) {
            return false;
        }
        if (studentDTO.getNumber().length() != 6) {
            return false;
        }
        return studentService.deleteStudent(studentDTO.getSeria(), studentDTO.getNumber());
    }

    public boolean saveStudent(SaveStudentDTO saveStudentDTO) {
        return studentService.saveStudent(saveStudentDTO.getName(),
                saveStudentDTO.getLastName(), saveStudentDTO.getSeria(), saveStudentDTO.getNumber(),
                saveStudentDTO.getBirthDate(), saveStudentDTO.getBirthPlace(),
                saveStudentDTO.getFacultyName(), saveStudentDTO.getPhoneNumber(),
                saveStudentDTO.getEMail(), saveStudentDTO.getAddress());
    }
}