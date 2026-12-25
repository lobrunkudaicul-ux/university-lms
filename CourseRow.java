package com.iitu.lms.models;

import lombok.Value;

/** Строка таблицы предметов: предмет + имя преподавателя. */
@Value
public class CourseRow {
    Course course;
    String teacherName;
}
