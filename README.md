# Task Manager API

CRUD-сервис для управления задачами на Java и Spring Boot. Учебный проект, демонстрирующий REST API, валидацию, работу с JPA, миграции Flyway, обработку ошибок и тесты.

## Стек технологий
* **Java 21**, **Spring Boot 3.3.4**
* **PostgreSQL**, **Flyway** (миграции, `ddl-auto=validate`)
* **Spring Data JPA / Hibernate**
* **JUnit 5, Mockito, MockMvc** (тестирование)
* **Gradle**

## Функциональность
* Создание задачи (`POST /api/tasks`)
* Получение списка задач (`GET /api/tasks`)
* Получение задачи по ID (`GET /api/tasks/{id}`)
* Обновление задачи (`PUT /api/tasks/{id}`)
* Изменение статуса (`PATCH /api/tasks/{id}/status`)
* Удаление задачи (`DELETE /api/tasks/{id}`)
* Валидация входных данных, включая допустимые статусы `TODO`, `IN_PROGRESS`, `DONE`
* Единый формат ошибок: 400 (валидация, битый JSON, неверный тип параметра), 404 (не найдено), 405 (метод не поддерживается), 500 (внутренняя ошибка)

## Архитектура

`controller` -> `service` -> `repository` -> PostgreSQL. Входные и выходные данные передаются через DTO; сущность `Task` не отдаётся клиенту напрямую. Схему БД создаёт Flyway, Hibernate только валидирует маппинг.

## Запуск

### Предварительные требования
* JDK 21
* PostgreSQL
* Созданная БД `task_manager`

### Инструкция
1. Клонируйте репозиторий:

```bash
git clone https://github.com/skvinyt/task-manager-api.git
cd task-manager-api
```

2. Настройте подключение к БД в `src/main/resources/application.properties` (или через переменные окружения).
3. Запустите приложение:

```bash
./gradlew bootRun
```

4. API доступно по адресу `http://localhost:8080`.

### Пример запроса

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Новая задача", "description": "Описание"}'
```

## Запуск тестов

```bash
./gradlew test
```

Тесты не требуют PostgreSQL: сервис тестируется юнит-тестами с Mockito, контроллер — через `@WebMvcTest` и MockMvc. Покрыты создание/чтение/обновление/удаление, 404, валидация статусов и пустого заголовка, битый JSON и ответ 500 без утечки внутреннего сообщения. Для теста репозитория с реальной PostgreSQL при необходимости используйте Testcontainers (в текущем наборе его нет).

## Другие проекты
* [Finance Tracker API](https://github.com/skvinyt/finance-tracker-api) — REST API для учёта финансов с транзакциями, отчётами, асинхронными уведомлениями и Circuit Breaker.
* [Notification Service](https://github.com/skvinyt/notification-service) — микросервис для отправки уведомлений.
