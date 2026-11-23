# Task Manager API

CRUD-сервис для управления задачами, написанный на Java (Spring Boot).

## Стек
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- PostgreSQL
- Flyway (миграции)
- JUnit 5, Mockito, MockMvc (тесты)

## Функциональность
- Создание задачи (POST /api/tasks)
- Получение списка задач (GET /api/tasks)
- Получение задачи по ID (GET /api/tasks/{id})
- Обновление задачи (PUT /api/tasks/{id})
- Изменение статуса (PATCH /api/tasks/{id}/status)
- Удаление задачи (DELETE /api/tasks/{id})
- Валидация входных данных
- Глобальная обработка ошибок (400, 404, 500)

## Запуск
1. Создайте базу данных `task_manager` в PostgreSQL.
2. Укажите параметры подключения в `src/main/resources/application.properties`.
3. Выполните `./gradlew bootRun`.

## Тесты
```bash
./gradlew test