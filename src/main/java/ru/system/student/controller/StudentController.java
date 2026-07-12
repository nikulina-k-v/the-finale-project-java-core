package ru.system.student.controller;

import ru.system.student.dto.DeleteStudentDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
import ru.system.student.service.StudentService;
import ru.system.student.service.impl.StudentServiceImpl;

public class StudentController {

    StudentService studentService = new StudentServiceImpl();

    public String getStudent(GetStudentDTO studentDTO) {
        return studentService.getStudent(studentDTO.seria(), studentDTO.number());
    }

    public boolean deleteStudent(DeleteStudentDTO studentDTO) {
        return studentService.deleteStudent(studentDTO.seria(), studentDTO.number());
    }

    public boolean saveStudent(SaveStudentDTO saveStudentDTO) {
        return studentService.saveStudent(saveStudentDTO.name(),
                saveStudentDTO.lastName(), saveStudentDTO.seria(), saveStudentDTO.number(),
                saveStudentDTO.birthDate(), saveStudentDTO.birthPlace(),
                saveStudentDTO.facultyName(), saveStudentDTO.phoneNumber(),
                saveStudentDTO.eMail(), saveStudentDTO.address());
    }
}