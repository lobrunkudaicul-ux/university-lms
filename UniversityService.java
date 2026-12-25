package com.iitu.lms.services;

import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversityService {

    private final UniversitySystem system = UniversitySystem.getInstance();

    public UniversitySystem getSystem() { return system; }
    public String getUniversityName() { return system.getUniversityName(); }
    public String getAcademicYear() { return system.getAcademicYear(); }
    public String getCurrentSemester() { return system.getCurrentSemester(); }
    public List<String> getFaculties() { return system.getFaculties(); }
}
