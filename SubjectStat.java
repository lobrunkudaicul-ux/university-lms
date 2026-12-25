package com.iitu.lms.models;

import lombok.Value;

/** Успеваемость по предмету. */
@Value
public class SubjectStat {
    String courseName;
    String averageText;
    int count;
}
