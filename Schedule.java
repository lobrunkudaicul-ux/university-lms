package com.iitu.lms.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    private Long id;
    private Long courseId;
    private String room;
    private String day;
    private String time;
    private String group;
}
