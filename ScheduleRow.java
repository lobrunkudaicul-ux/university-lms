package com.iitu.lms.models;

import lombok.Value;

/** Строка расписания с названием предмета и преподавателем. */
@Value
public class ScheduleRow {
    Schedule schedule;
    String courseName;
    String teacherName;
}
