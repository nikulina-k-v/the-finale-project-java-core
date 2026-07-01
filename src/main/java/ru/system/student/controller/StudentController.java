package ru.system.student.controller;

import ru.system.student.dto.DeleteStudenDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
import ru.system.student.model.Student;
import ru.system.student.service.StudentService;
import ru.system.student.service.impl.StudentServiceImpl;

import static ru.system.student.validation.StudentValidation.validateSeriaAndNumber;

public class StudentController {

    StudentService studentService = new StudentServiceImpl();

    public String getStudent(GetStudentDTO studentDTO) {
        String validationMessage = validateSeriaAndNumber(studentDTO.getSeria(), studentDTO.getNumber());
        if (validationMessage == null) {
            return studentService.getStudent(studentDTO.getSeria(), studentDTO.getNumber());
        } else {
            return validationMessage;
        }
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
