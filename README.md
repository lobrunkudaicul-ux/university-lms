# University Learning Management System

Веб-приложение для управления учебным процессом IITU (учебный год 2026–2027).
Паттерн проектирования: **Singleton** (класс `UniversitySystem`).

## Требования
- JDK 17 или новее
- IntelliJ IDEA (Community или Ultimate)
- Maven (встроен в IntelliJ)

## Запуск в IntelliJ IDEA
1. Откройте `File → Open` и выберите папку `university-lms` (файл `pom.xml`).
2. Дождитесь, пока IntelliJ загрузит зависимости Maven.
3. Включите обработку аннотаций для Lombok: `Settings → Build → Compiler → Annotation Processors → Enable annotation processing`.
4. Откройте `src/main/java/com/iitu/lms/LmsApplication.java` и нажмите ▶ Run.
5. Откройте в браузере: **http://localhost:8080**

Остановить приложение: кнопка ■ Stop в IntelliJ.

## Разделы
- `/` — Главная панель (статистика, последние студенты, ближайшие занятия)
- `/students` — Студенты: добавление, редактирование, удаление, поиск по имени и ID, средний балл
- `/teachers` — Преподаватели и их предметы
- `/courses` — Предметы, кредиты, назначение преподавателя
- `/schedule` — Расписание с фильтром по группам
- `/grades` — Оценки, средний балл, успеваемость по предметам
- `/university` — Информация об университете и факультетах
- `/singleton` — Демонстрация паттерна Singleton

## Важно
Данные хранятся в памяти (`ArrayList`). При перезапуске приложения все изменения сбрасываются к демонстрационным данным.
