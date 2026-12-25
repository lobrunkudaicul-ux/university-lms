package com.iitu.lms.services;

import com.iitu.lms.singleton.UniversitySystem;
import org.springframework.stereotype.Service;

/** Сервис для страницы демонстрации Singleton. */
@Service
public class SingletonService {

    public UniversitySystem first() { return UniversitySystem.getInstance(); }
    public UniversitySystem second() { return UniversitySystem.getInstance(); }
}
