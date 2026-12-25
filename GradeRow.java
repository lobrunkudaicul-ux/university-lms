package com.iitu.lms.models;

import lombok.Value;

/** Строка таблицы оценок. */
@Value
public class GradeRow {
    Grade grade;
    String studentName;
    String courseName;
}
