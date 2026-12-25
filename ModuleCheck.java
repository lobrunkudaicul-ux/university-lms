package com.iitu.lms.singleton;

import lombok.Value;

/** Результат проверки: использует ли модуль общий экземпляр UniversitySystem. */
@Value
public class ModuleCheck {
    String name;
    boolean usesSameInstance;
}
