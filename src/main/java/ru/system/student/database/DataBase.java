package ru.system.student.database;

import ru.system.student.model.Faculty;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataBase {

    public final static Map<Passport, Student> STUDENTS = new HashMap<>();

    public final static List<Faculty> FACULTIES =
            List.of(new Faculty("Математический", "+79998860065", "math@mail.ru"),
                    new Faculty("Биологический", "+79998861223", "bio@mail.ru"),
                    new Faculty("Физический", "+79998860000", "fiz@mail.ru"),
                    new Faculty("Экономический", "+79998867777", "econom@mail.ru"));
}