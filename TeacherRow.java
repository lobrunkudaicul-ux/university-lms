package com.iitu.lms.models;

import lombok.Value;

import java.util.List;

/** Строка таблицы преподавателей: преподаватель + его предметы. */
@Value
public class TeacherRow {
    Teacher teacher;
    List<String> courseNames;
}
